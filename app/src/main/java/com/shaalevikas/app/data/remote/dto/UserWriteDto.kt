package com.shaalevikas.app.data.remote.dto

import kotlinx.serialization.Serializable

@Serializable
data class UserWriteDto(
    val id: String,
    val name: String,
    val email: String,
    val role: String
)
