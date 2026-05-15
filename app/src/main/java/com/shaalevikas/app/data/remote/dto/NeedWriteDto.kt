package com.shaalevikas.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NeedWriteDto(
    val title: String,
    val description: String,
    val category: String,
    @SerialName("cost_estimate")
    val costEstimate: Double,
    @SerialName("amount_collected")
    val amountCollected: Double = 0.0,
    @SerialName("progress_percentage")
    val progressPercentage: Double = 0.0,
    val status: String,
    @SerialName("image_url")
    val imageUrl: String? = null,
    @SerialName("before_image_url")
    val beforeImageUrl: String? = null,
    @SerialName("after_image_url")
    val afterImageUrl: String? = null,
    @SerialName("created_by")
    val createdBy: String? = null
)

@Serializable
data class NeedProgressDto(
    @SerialName("amount_collected")
    val amountCollected: Double,
    @SerialName("progress_percentage")
    val progressPercentage: Double,
    val status: String
)

@Serializable
data class PledgeCreateDto(
    @SerialName("need_id")
    val needId: String,
    @SerialName("user_id")
    val userId: String,
    @SerialName("pledged_amount")
    val pledgedAmount: Double,
    val message: String
)
