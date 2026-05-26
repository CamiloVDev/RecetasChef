package com.example.recetas_chef.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas_chef.data.repository.RecipeRepositoryImpl
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.usecase.AddRecipeUseCase
import com.example.recetas_chef.presentation.states.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class AddRecipeViewModel(
    private val addRecipeUseCase: AddRecipeUseCase = AddRecipeUseCase(RecipeRepositoryImpl())
) : ViewModel() {
    private val _addRecipeState = MutableStateFlow<UiState<Recipe>?>(null)
    val addRecipeState: StateFlow<UiState<Recipe>?> = _addRecipeState.asStateFlow()
    fun addRecipe(
        title: String,
        description: String,
        ingredients: String,
        steps: String,
        category: String,
        preparationTime: Int,
        imageUrl: String
    ) {
        viewModelScope.launch {
            _addRecipeState.value = UiState.Loading
            try {
                val imageUrlToUse = if (imageUrl.isBlank()) null else imageUrl
                val result = addRecipeUseCase(
                    title = title,
                    description = description,
                    ingredients = ingredients,
                    steps = steps,
                    category = category,
                    preparationTime = preparationTime,
                    imageUrl = imageUrlToUse
                )
                _addRecipeState.value = UiState.Success(result)
            } catch (e: Exception) {
                e.printStackTrace()
                _addRecipeState.value = UiState.Error(e.message ?: "Ocurrió un error al guardar la receta")
            }
        }
    }
    fun resetState() {
        _addRecipeState.value = null
    }
}
