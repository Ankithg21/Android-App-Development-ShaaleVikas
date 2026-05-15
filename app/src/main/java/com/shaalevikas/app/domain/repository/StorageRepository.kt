package com.shaalevikas.app.domain.repository

import android.net.Uri

interface StorageRepository {
    suspend fun uploadNeedImage(uri: Uri, folder: String): Result<String>
}
