package com.shaalevikas.app.domain.repository

import com.shaalevikas.app.data.remote.dto.NeedWriteDto
import com.shaalevikas.app.domain.model.SchoolNeed
import kotlinx.coroutines.flow.Flow

interface NeedRepository {
    suspend fun getNeeds(): Result<List<SchoolNeed>>
    suspend fun getNeed(id: String): Result<SchoolNeed>
    suspend fun createNeed(need: NeedWriteDto): Result<SchoolNeed>
    suspend fun updateNeed(id: String, need: NeedWriteDto): Result<SchoolNeed>
    suspend fun updateProgress(id: String, amountCollected: Double, progressPercentage: Double, status: String): Result<Unit>
    suspend fun deleteNeed(id: String): Result<Unit>
    fun observeNeedChanges(): Flow<Unit>
}
