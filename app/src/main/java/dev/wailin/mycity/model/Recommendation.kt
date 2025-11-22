package dev.wailin.mycity.model

data class Recommendation(
    val id: Int,
    val categoryId: Int,
    val title: String,
    val shortDescription: String,
    val description: String,
    val thumbnailUrl: String? = null,
    val rating: Double? = null, // 0.0..5.0
    val ratingCount: Int? = null,
)
