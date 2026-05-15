package com.shaalevikas.app.data.repository

import android.content.Context
import android.net.Uri
import com.shaalevikas.app.data.local.SessionManager
import com.shaalevikas.app.data.remote.SupabaseManager
import com.shaalevikas.app.domain.repository.StorageRepository
import com.shaalevikas.app.utils.AppConstants
import dagger.hilt.android.qualifiers.ApplicationContext
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.content.ByteArrayContent
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseStorageRepository @Inject constructor(
    @ApplicationContext private val context: Context,
    private val manager: SupabaseManager,
    private val sessionManager: SessionManager
) : StorageRepository {
    override suspend fun uploadNeedImage(uri: Uri, folder: String): Result<String> = runCatching {
        val session = sessionManager.currentSession() ?: error("Please sign in to upload images.")
        val resolver = context.contentResolver
        val mime = resolver.getType(uri) ?: "image/jpeg"
        val bytes = resolver.openInputStream(uri)?.use { it.readBytes() }
            ?: error("Unable to read selected image.")
        val extension = when {
            mime.contains("png") -> "png"
            mime.contains("webp") -> "webp"
            else -> "jpg"
        }
        val safeFolder = folder.trim('/').ifBlank { "needs" }
        val path = "$safeFolder/${System.currentTimeMillis()}.$extension"
        val response = manager.httpClient.post("${manager.storageUrl}/object/${AppConstants.STORAGE_BUCKET}/$path") {
            header("apikey", AppConstants.SUPABASE_ANON_KEY)
            header(HttpHeaders.Authorization, "Bearer ${session.accessToken}")
            header("x-upsert", "true")
            setBody(ByteArrayContent(bytes, ContentType.parse(mime)))
        }
        response.requireSuccess("Image upload failed.")
        "${manager.storageUrl}/object/public/${AppConstants.STORAGE_BUCKET}/$path"
    }
}
