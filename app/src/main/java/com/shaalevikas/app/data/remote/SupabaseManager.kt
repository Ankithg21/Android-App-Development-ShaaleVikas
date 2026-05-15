package com.shaalevikas.app.data.remote

import com.shaalevikas.app.data.local.SessionManager
import com.shaalevikas.app.utils.AppConstants
import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseManager @Inject constructor(
    val httpClient: HttpClient,
    private val sessionManager: SessionManager
) {
    val authUrl: String = "${AppConstants.SUPABASE_URL}/auth/v1"
    val restUrl: String = "${AppConstants.SUPABASE_URL}/rest/v1"
    val storageUrl: String = "${AppConstants.SUPABASE_URL}/storage/v1"
    val realtimeUrl: String = AppConstants.SUPABASE_URL
        .replace("https://", "wss://")
        .replace("http://", "ws://") + "/realtime/v1/websocket?apikey=${AppConstants.SUPABASE_ANON_KEY}&vsn=1.0.0"

    suspend fun currentAccessToken(): String? = sessionManager.currentSession()?.accessToken

    fun applyHeaders(
        builder: HttpRequestBuilder,
        accessToken: String? = null,
        prefer: String? = null
    ) {
        val bearer = accessToken ?: AppConstants.SUPABASE_ANON_KEY
        builder.header("apikey", AppConstants.SUPABASE_ANON_KEY)
        builder.header(HttpHeaders.Authorization, "Bearer $bearer")
        builder.header(HttpHeaders.ContentType, ContentType.Application.Json)
        if (prefer != null) builder.header("Prefer", prefer)
    }
}
