package com.example.recetas_chef.presentation.viewmodels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas_chef.data.repository.RecipeRepositoryImpl
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.usecase.GetRecipesUseCase
import com.example.recetas_chef.presentation.states.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
class RecipeListViewModel(
    private val getRecipesUseCase: GetRecipesUseCase = GetRecipesUseCase(RecipeRepositoryImpl())
) : ViewModel() {
    private val _recipesState = MutableStateFlow<UiState<List<Recipe>>>(UiState.Loading)
    val recipesState: StateFlow<UiState<List<Recipe>>> = _recipesState.asStateFlow()
    init {
        fetchRecipes()
    }
    fun fetchRecipes() {
        viewModelScope.launch {
            _recipesState.value = UiState.Loading
            try {
                val list = getRecipesUseCase()
                _recipesState.value = UiState.Success(list)
            } catch (e: Exception) {
                e.printStackTrace()
                _recipesState.value = UiState.Error(e.message ?: "No se pudo cargar la lista de recetas")
            }
        }
    }
}
