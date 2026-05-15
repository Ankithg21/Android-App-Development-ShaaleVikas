package com.shaalevikas.app.domain.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.math.roundToInt

@Serializable
data class SchoolNeed(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    @SerialName("cost_estimate")
    val costEstimate: Double,
    @SerialName("amount_collected")
    val amountCollected: Double,
    @SerialName("progress_percentage")
    val progressPercentage: Double,
    val status: String,
    @SerialName("image_url")
    val imageUrl: String? = null,
    @SerialName("before_image_url")
    val beforeImageUrl: String? = null,
    @SerialName("after_image_url")
    val afterImageUrl: String? = null,
    @SerialName("created_by")
    val createdBy: String? = null,
    @SerialName("created_at")
    val createdAt: String = ""
) {
    val safeProgress: Float
        get() = progressPercentage.coerceIn(0.0, 100.0).toFloat() / 100f

    val roundedProgress: Int
        get() = progressPercentage.coerceIn(0.0, 100.0).roundToInt()
}
