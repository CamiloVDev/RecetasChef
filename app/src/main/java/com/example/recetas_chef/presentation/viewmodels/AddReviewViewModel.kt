package com.example.recetas_chef.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas_chef.data.repository.RecipeRepositoryImpl
import com.example.recetas_chef.domain.model.Review
import com.example.recetas_chef.domain.usecase.AddReviewUseCase
import com.example.recetas_chef.presentation.states.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class AddReviewViewModel(
    private val addReviewUseCase: AddReviewUseCase = AddReviewUseCase(RecipeRepositoryImpl())
) : ViewModel() {
    private val _addReviewState = MutableStateFlow<UiState<Review?>>(UiState.Success(null))
    val addReviewState: StateFlow<UiState<Review?>> = _addReviewState.asStateFlow()
    fun submitReview(recipeId: Int, reviewerName: String, comment: String, rating: Int) {
        if (reviewerName.trim().isEmpty() || comment.trim().isEmpty()) {
            _addReviewState.value = UiState.Error("Por favor, completa todos los campos obligatorios.")
            return
        }
        if (rating < 1 || rating > 5) {
            _addReviewState.value = UiState.Error("La puntuación debe ser entre 1 y 5 estrellas.")
            return
        }
        viewModelScope.launch {
            _addReviewState.value = UiState.Loading
            try {
                val review = addReviewUseCase(recipeId, reviewerName, comment, rating)
                _addReviewState.value = UiState.Success(review)
            } catch (e: Exception) {
                e.printStackTrace()
                _addReviewState.value = UiState.Error(e.message ?: "No se pudo registrar la opinión")
            }
        }
    }
    fun resetState() {
        _addReviewState.value = UiState.Success(null)
    }
}
