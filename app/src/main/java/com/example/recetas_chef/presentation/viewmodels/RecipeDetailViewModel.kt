package com.example.recetas_chef.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas_chef.data.repository.RecipeRepositoryImpl
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.usecase.GetRecipeDetailUseCase
import com.example.recetas_chef.domain.usecase.GetRecipeStatsUseCase
import com.example.recetas_chef.domain.usecase.IncrementPreparationCountUseCase
import com.example.recetas_chef.presentation.states.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class RecipeDetailViewModel(
    private val getRecipeDetailUseCase: GetRecipeDetailUseCase = GetRecipeDetailUseCase(RecipeRepositoryImpl()),
    private val getRecipeStatsUseCase: GetRecipeStatsUseCase = GetRecipeStatsUseCase(RecipeRepositoryImpl()),
    private val incrementPreparationCountUseCase: IncrementPreparationCountUseCase = IncrementPreparationCountUseCase(RecipeRepositoryImpl())
) : ViewModel() {
    private val _recipeState = MutableStateFlow<UiState<Recipe>>(UiState.Loading)
    val recipeState: StateFlow<UiState<Recipe>> = _recipeState.asStateFlow()
    private val _statsState = MutableStateFlow<UiState<RecipeStats>>(UiState.Loading)
    val statsState: StateFlow<UiState<RecipeStats>> = _statsState.asStateFlow()
    fun loadRecipe(id: Int) {
        viewModelScope.launch {
            _recipeState.value = UiState.Loading
            _statsState.value = UiState.Loading
            try {
                val recipe = getRecipeDetailUseCase(id)
                _recipeState.value = UiState.Success(recipe)
                val stats = getRecipeStatsUseCase(id)
                _statsState.value = UiState.Success(stats)
            } catch (e: Exception) {
                e.printStackTrace()
                _recipeState.value = UiState.Error(e.message ?: "No se pudo cargar la receta")
                _statsState.value = UiState.Error(e.message ?: "No se pudieron cargar las estadísticas")
            }
        }
    }
    fun prepareRecipe(id: Int) {
        viewModelScope.launch {
            val success = incrementPreparationCountUseCase(id)
            if (success) {
                loadRecipe(id)
            }
        }
    }
}
