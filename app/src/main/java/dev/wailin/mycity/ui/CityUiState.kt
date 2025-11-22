package dev.wailin.mycity.ui

import dev.wailin.mycity.model.Category
import dev.wailin.mycity.model.Recommendation

data class CityUiState (
    val selectedCategory: Category? = null,
    val selectedRecommendation: Recommendation? = null,
)