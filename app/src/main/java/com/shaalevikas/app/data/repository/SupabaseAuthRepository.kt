package com.shaalevikas.app.data.repository

import com.shaalevikas.app.data.local.SessionManager
import com.shaalevikas.app.data.remote.SupabaseManager
import com.shaalevikas.app.data.remote.dto.AuthRequest
import com.shaalevikas.app.data.remote.dto.AuthResponseDto
import com.shaalevikas.app.data.remote.dto.RefreshRequest
import com.shaalevikas.app.data.remote.dto.UserWriteDto
import com.shaalevikas.app.domain.model.AppUser
import com.shaalevikas.app.domain.model.AuthSession
import com.shaalevikas.app.domain.model.UserRole
import com.shaalevikas.app.domain.repository.AuthRepository
import com.shaalevikas.app.utils.AppConstants
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseAuthRepository @Inject constructor(
    private val manager: SupabaseManager,
    private val sessionManager: SessionManager
) : AuthRepository {
    override val session: Flow<AuthSession?> = sessionManager.session

    override suspend fun signIn(email: String, password: String): Result<AuthSession> = runCatching {
        val auth = authenticate("token?grant_type=password", AuthRequest(email.trim(), password))
        val accessToken = auth.accessToken ?: error("Supabase did not return an access token.")
        val userId = auth.user?.id ?: error("Supabase did not return a user id.")
        val profile = getProfile(userId, accessToken) ?: upsertProfile(
            id = userId,
            name = email.substringBefore("@").replaceFirstChar { it.uppercase() },
            email = email.trim(),
            role = AppConstants.ROLE_ALUMNI,
            accessToken = accessToken
        )
        val session = auth.toSession(profile)
        sessionManager.save(session)
        session
    }

    override suspend fun signUp(
        name: String,
        email: String,
        password: String,
        role: UserRole
    ): Result<AuthSession> = runCatching {
        val metadata = buildJsonObject {
            put("name", name.trim())
            put("role", role.wireName)
        }
        val auth = authenticate("signup", AuthRequest(email.trim(), password, metadata))
        val accessToken = auth.accessToken
            ?: error("Signup succeeded, but email confirmation is enabled. Confirm the account in Supabase, then sign in.")
        val userId = auth.user?.id ?: error("Supabase did not return a user id.")
        val profile = upsertProfile(
            id = userId,
            name = name.trim(),
            email = email.trim(),
            role = role.wireName,
            accessToken = accessToken
        )
        val session = auth.toSession(profile)
        sessionManager.save(session)
        session
    }

    override suspend fun refreshSession(): Result<AuthSession?> = runCatching {
        val current = sessionManager.currentSession() ?: return@runCatching null
        val now = System.currentTimeMillis() / 1000
        if (current.expiresAtEpochSeconds > now + 60) return@runCatching current

        val response = manager.httpClient.post("${manager.authUrl}/token?grant_type=refresh_token") {
            manager.applyHeaders(this)
            setBody(RefreshRequest(current.refreshToken))
        }
        response.requireSuccess("Unable to refresh session.")
        val auth = response.body<AuthResponseDto>().requireSession()
        val profile = getProfile(auth.user?.id ?: current.userId, auth.accessToken) ?: AppUser(
            id = current.userId,
            name = current.name,
            email = current.email,
            role = current.role
        )
        auth.toSession(profile).also { sessionManager.save(it) }
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        val current = sessionManager.currentSession()
        if (current != null) {
            val response = manager.httpClient.post("${manager.authUrl}/logout") {
                manager.applyHeaders(this, current.accessToken)
            }
            if (response.status.value !in 200..299 && response.status.value != 401) {
                error(response.errorText("Logout failed."))
            }
        }
        sessionManager.clear()
    }

    private suspend fun authenticate(path: String, request: AuthRequest): AuthResponseDto {
        val response = manager.httpClient.post("${manager.authUrl}/$path") {
            manager.applyHeaders(this)
            setBody(request)
        }
        response.requireSuccess("Authentication failed.")
        return response.body<AuthResponseDto>().requireSession()
    }

    private suspend fun getProfile(userId: String, accessToken: String?): AppUser? {
        val response = manager.httpClient.get("${manager.restUrl}/users") {
            manager.applyHeaders(this, accessToken)
            parameter("select", "*")
            parameter("id", "eq.$userId")
            parameter("limit", "1")
        }
        if (response.status.value !in 200..299) return null
        return response.body<List<AppUser>>().firstOrNull()
    }

    private suspend fun upsertProfile(
        id: String,
        name: String,
        email: String,
        role: String,
        accessToken: String
    ): AppUser {
        val safeName = name.ifBlank { email.substringBefore("@") }
        val response = manager.httpClient.post("${manager.restUrl}/users") {
            manager.applyHeaders(this, accessToken, prefer = "resolution=merge-duplicates,return=representation")
            parameter("on_conflict", "id")
            setBody(UserWriteDto(id = id, name = safeName, email = email, role = role))
        }
        response.requireSuccess("Unable to save profile.")
        return response.body<List<AppUser>>().firstOrNull()
            ?: AppUser(id = id, name = safeName, email = email, role = role)
    }

    private fun AuthResponseDto.requireSession(): AuthResponseDto {
        if (accessToken.isNullOrBlank() || refreshToken.isNullOrBlank()) {
            error("Supabase did not return a session. Check email confirmation settings or credentials.")
        }
        return this
    }

    private fun AuthResponseDto.toSession(profile: AppUser): AuthSession {
        val now = System.currentTimeMillis() / 1000
        return AuthSession(
            accessToken = accessToken.orEmpty(),
            refreshToken = refreshToken.orEmpty(),
            userId = profile.id,
            email = profile.email,
            name = profile.name,
            role = profile.role,
            expiresAtEpochSeconds = now + (expiresIn ?: 3600L)
        )
    }
}

suspend fun HttpResponse.requireSuccess(defaultMessage: String) {
    if (status.value !in 200..299) error(errorText(defaultMessage))
}

suspend fun HttpResponse.errorText(defaultMessage: String): String {
    val text = bodyAsText().trim()
    return text.ifBlank { defaultMessage }.take(500)
}
