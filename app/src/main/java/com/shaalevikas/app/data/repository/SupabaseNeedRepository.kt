package com.shaalevikas.app.data.repository

import com.shaalevikas.app.data.remote.SupabaseManager
import com.shaalevikas.app.data.remote.SupabaseRealtimeService
import com.shaalevikas.app.data.remote.dto.NeedProgressDto
import com.shaalevikas.app.data.remote.dto.NeedWriteDto
import com.shaalevikas.app.domain.model.SchoolNeed
import com.shaalevikas.app.domain.repository.NeedRepository
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SupabaseNeedRepository @Inject constructor(
    private val manager: SupabaseManager,
    private val realtimeService: SupabaseRealtimeService
) : NeedRepository {
    override suspend fun getNeeds(): Result<List<SchoolNeed>> = runCatching {
        val response = manager.httpClient.get("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("select", "*")
            parameter("order", "created_at.desc")
        }
        response.requireSuccess("Unable to load school needs.")
        response.body()
    }

    override suspend fun getNeed(id: String): Result<SchoolNeed> = runCatching {
        val response = manager.httpClient.get("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("select", "*")
            parameter("id", "eq.$id")
            parameter("limit", "1")
        }
        response.requireSuccess("Unable to load need details.")
        response.body<List<SchoolNeed>>().firstOrNull() ?: error("Need not found.")
    }

    override suspend fun createNeed(need: NeedWriteDto): Result<SchoolNeed> = runCatching {
        val response = manager.httpClient.post("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken(), prefer = "return=representation")
            setBody(need)
        }
        response.requireSuccess("Unable to create need.")
        response.body<List<SchoolNeed>>().firstOrNull() ?: error("Created need was not returned.")
    }

    override suspend fun updateNeed(id: String, need: NeedWriteDto): Result<SchoolNeed> = runCatching {
        val response = manager.httpClient.patch("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken(), prefer = "return=representation")
            parameter("id", "eq.$id")
            setBody(need)
        }
        response.requireSuccess("Unable to update need.")
        response.body<List<SchoolNeed>>().firstOrNull() ?: error("Updated need was not returned.")
    }

    override suspend fun updateProgress(
        id: String,
        amountCollected: Double,
        progressPercentage: Double,
        status: String
    ): Result<Unit> = runCatching {
        val response = manager.httpClient.patch("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("id", "eq.$id")
            setBody(
                NeedProgressDto(
                    amountCollected = amountCollected,
                    progressPercentage = progressPercentage.coerceIn(0.0, 100.0),
                    status = status
                )
            )
        }
        response.requireSuccess("Unable to update progress.")
    }

    override suspend fun deleteNeed(id: String): Result<Unit> = runCatching {
        val response = manager.httpClient.delete("${manager.restUrl}/needs") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("id", "eq.$id")
        }
        response.requireSuccess("Unable to delete need.")
    }

    override fun observeNeedChanges(): Flow<Unit> = realtimeService.tableEvents("needs")
}
