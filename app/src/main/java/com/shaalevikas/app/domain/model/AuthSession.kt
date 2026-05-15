package com.shaalevikas.app.domain.model

data class AuthSession(
    val accessToken: String,
    val refreshToken: String,
    val userId: String,
    val email: String,
    val name: String,
    val role: String,
    val expiresAtEpochSeconds: Long
) {
    val isAdmin: Boolean
        get() = role.equals("admin", ignoreCase = true)
}
