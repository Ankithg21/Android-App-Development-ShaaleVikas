package com.shaalevikas.app.data.repository

import com.shaalevikas.app.data.local.SessionManager
import com.shaalevikas.app.data.remote.SupabaseManager
import com.shaalevikas.app.data.remote.SupabaseRealtimeService
import com.shaalevikas.app.data.remote.dto.PledgeCreateDto
import com.shaalevikas.app.domain.model.AppUser
import com.shaalevikas.app.domain.model.Pledge
import com.shaalevikas.app.domain.model.PledgeWithUser
import com.shaalevikas.app.domain.repository.NeedRepository
import com.shaalevikas.app.domain.repository.PledgeRepository
import com.shaalevikas.app.utils.AppConstants
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.roundToInt

@Singleton
class SupabasePledgeRepository @Inject constructor(
    private val manager: SupabaseManager,
    private val sessionManager: SessionManager,
    private val realtimeService: SupabaseRealtimeService,
    private val needRepository: NeedRepository
) : PledgeRepository {
    override suspend fun pledgeSupport(needId: String, amount: Double, message: String): Result<Pledge> = runCatching {
        val session = sessionManager.currentSession() ?: error("Please sign in to pledge support.")
        require(amount > 0) { "Enter a pledge amount greater than zero." }

        val response = manager.httpClient.post("${manager.restUrl}/pledges") {
            manager.applyHeaders(this, session.accessToken, prefer = "return=representation")
            setBody(
                PledgeCreateDto(
                    needId = needId,
                    userId = session.userId,
                    pledgedAmount = amount,
                    message = message.trim()
                )
            )
        }
        response.requireSuccess("Unable to record pledge.")
        val pledge = response.body<List<Pledge>>().firstOrNull() ?: error("Created pledge was not returned.")

        needRepository.getNeed(needId).onSuccess { need ->
            val collected = need.amountCollected + amount
            val progress = ((collected / need.costEstimate) * 100.0).coerceIn(0.0, 100.0)
            val status = when {
                progress.roundToInt() >= 100 -> AppConstants.STATUS_COMPLETED
                progress > 0 -> AppConstants.STATUS_IN_PROGRESS
                else -> AppConstants.STATUS_OPEN
            }
            needRepository.updateProgress(need.id, collected, progress, status)
        }
        pledge
    }

    override suspend fun getPledgesForNeed(needId: String): Result<List<PledgeWithUser>> = runCatching {
        val response = manager.httpClient.get("${manager.restUrl}/pledges") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("select", "*")
            parameter("need_id", "eq.$needId")
            parameter("order", "pledged_amount.desc")
        }
        response.requireSuccess("Unable to load supporters.")
        withSupporterNames(response.body())
    }

    override suspend fun getPledgesForCurrentUser(): Result<List<PledgeWithUser>> = runCatching {
        val session = sessionManager.currentSession() ?: error("Please sign in.")
        val response = manager.httpClient.get("${manager.restUrl}/pledges") {
            manager.applyHeaders(this, session.accessToken)
            parameter("select", "*")
            parameter("user_id", "eq.${session.userId}")
            parameter("order", "created_at.desc")
        }
        response.requireSuccess("Unable to load pledge history.")
        withSupporterNames(response.body())
    }

    override suspend fun getHallOfFame(): Result<List<PledgeWithUser>> = runCatching {
        val response = manager.httpClient.get("${manager.restUrl}/pledges") {
            manager.applyHeaders(this, manager.currentAccessToken())
            parameter("select", "*")
            parameter("order", "pledged_amount.desc")
            parameter("limit", "100")
        }
        response.requireSuccess("Unable to load donor hall of fame.")
        withSupporterNames(response.body()).sortedByDescending { it.pledge.pledgedAmount }
    }

    override fun observePledgeChanges(): Flow<Unit> = realtimeService.tableEvents("pledges")

    private suspend fun withSupporterNames(pledges: List<Pledge>): List<PledgeWithUser> {
        if (pledges.isEmpty()) return emptyList()
        val ids = pledges.map { it.userId }.distinct()
        val users = runCatching {
            val response = manager.httpClient.get("${manager.restUrl}/users") {
                manager.applyHeaders(this, manager.currentAccessToken())
                parameter("select", "*")
                parameter("id", "in.(${ids.joinToString(",")})")
            }
            if (response.status.value !in 200..299) emptyList() else response.body<List<AppUser>>()
        }.getOrDefault(emptyList()).associateBy { it.id }

        return pledges.map {
            val user = users[it.userId]
            PledgeWithUser(
                pledge = it,
                supporterName = user?.name ?: "Community Supporter",
                supporterRole = user?.role ?: AppConstants.ROLE_ALUMNI
            )
        }
    }
}
