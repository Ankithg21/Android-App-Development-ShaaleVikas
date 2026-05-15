package com.shaalevikas.app.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Pledge(
    val id: String,
    @SerialName("need_id")
    val needId: String,
    @SerialName("user_id")
    val userId: String,
    @SerialName("pledged_amount")
    val pledgedAmount: Double,
    val message: String = "",
    @SerialName("created_at")
    val createdAt: String = ""
)

data class PledgeWithUser(
    val pledge: Pledge,
    val supporterName: String,
    val supporterRole: String = "Alumni"
)
