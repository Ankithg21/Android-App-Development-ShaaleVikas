package com.shaalevikas.app.domain.repository

import com.shaalevikas.app.domain.model.AuthSession
import com.shaalevikas.app.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val session: Flow<AuthSession?>
    suspend fun signIn(email: String, password: String): Result<AuthSession>
    suspend fun signUp(name: String, email: String, password: String, role: UserRole): Result<AuthSession>
    suspend fun refreshSession(): Result<AuthSession?>
    suspend fun logout(): Result<Unit>
}
