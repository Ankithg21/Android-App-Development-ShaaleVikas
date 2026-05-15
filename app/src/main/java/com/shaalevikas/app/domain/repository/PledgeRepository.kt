package com.shaalevikas.app.domain.repository

import com.shaalevikas.app.domain.model.Pledge
import com.shaalevikas.app.domain.model.PledgeWithUser
import kotlinx.coroutines.flow.Flow

interface PledgeRepository {
    suspend fun pledgeSupport(needId: String, amount: Double, message: String): Result<Pledge>
    suspend fun getPledgesForNeed(needId: String): Result<List<PledgeWithUser>>
    suspend fun getPledgesForCurrentUser(): Result<List<PledgeWithUser>>
    suspend fun getHallOfFame(): Result<List<PledgeWithUser>>
    fun observePledgeChanges(): Flow<Unit>
}
