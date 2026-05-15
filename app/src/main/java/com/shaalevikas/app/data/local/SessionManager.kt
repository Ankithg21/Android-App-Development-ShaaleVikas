package com.shaalevikas.app.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.shaalevikas.app.domain.model.AuthSession
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import javax.inject.Singleton

private val Context.sessionDataStore by preferencesDataStore(name = "shaale_session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val accessToken = stringPreferencesKey("access_token")
        val refreshToken = stringPreferencesKey("refresh_token")
        val userId = stringPreferencesKey("user_id")
        val email = stringPreferencesKey("email")
        val name = stringPreferencesKey("name")
        val role = stringPreferencesKey("role")
        val expiresAt = longPreferencesKey("expires_at")
    }

    val session: Flow<AuthSession?> = context.sessionDataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            val accessToken = prefs[Keys.accessToken].orEmpty()
            val refreshToken = prefs[Keys.refreshToken].orEmpty()
            val userId = prefs[Keys.userId].orEmpty()
            if (accessToken.isBlank() || refreshToken.isBlank() || userId.isBlank()) {
                null
            } else {
                AuthSession(
                    accessToken = accessToken,
                    refreshToken = refreshToken,
                    userId = userId,
                    email = prefs[Keys.email].orEmpty(),
                    name = prefs[Keys.name].orEmpty(),
                    role = prefs[Keys.role].orEmpty(),
                    expiresAtEpochSeconds = prefs[Keys.expiresAt] ?: 0L
                )
            }
        }

    suspend fun currentSession(): AuthSession? = session.firstOrNull()

    suspend fun save(session: AuthSession) {
        context.sessionDataStore.edit { prefs ->
            prefs[Keys.accessToken] = session.accessToken
            prefs[Keys.refreshToken] = session.refreshToken
            prefs[Keys.userId] = session.userId
            prefs[Keys.email] = session.email
            prefs[Keys.name] = session.name
            prefs[Keys.role] = session.role
            prefs[Keys.expiresAt] = session.expiresAtEpochSeconds
        }
    }

    suspend fun clear() {
        context.sessionDataStore.edit { it.clear() }
    }
}
