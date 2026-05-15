package com.shaalevikas.app.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AppUser(
    val id: String,
    val name: String,
    val email: String,
    val role: String,
    @SerialName("created_at")
    val createdAt: String = ""
) {
    val roleType: UserRole
        get() = UserRole.fromWire(role)
}
