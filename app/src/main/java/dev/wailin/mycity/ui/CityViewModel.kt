package dev.wailin.mycity.ui

import androidx.lifecycle.ViewModel
import dev.wailin.mycity.model.Category
import dev.wailin.mycity.model.Recommendation
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class CityViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(CityUiState())
    val uiState: StateFlow<CityUiState> = _uiState.asStateFlow()

    fun resetUiState() {
        _uiState.update { currentState ->
            currentState.copy(
                selectedCategory = null,
                selectedRecommendation = null
            )
        }
    }

    fun selectCategory(category: Category) {
        _uiState.update { currentState ->
            currentState.copy(selectedCategory = category)
        }
    }

    fun unselectCategory() {
        _uiState.update { currentState ->
            currentState.copy(selectedCategory = null)
        }
    }

    fun selectRecommendation(recommendation: Recommendation) {
        _uiState.update { currentState ->
            currentState.copy(selectedRecommendation = recommendation)
        }
    }

    fun unselectRecommendation() {
        _uiState.update { currentState ->
            currentState.copy(selectedRecommendation = null)
        }
    }
}