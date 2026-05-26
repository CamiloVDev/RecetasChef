package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.repository.RecipeRepository
class IncrementPreparationCountUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(recipeId: Int): Boolean {
        return repository.incrementPreparationCount(recipeId)
    }
}
