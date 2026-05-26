package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.repository.RecipeRepository
class GetRecipeStatsUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(recipeId: Int): RecipeStats {
        return repository.getRecipeStats(recipeId)
    }
}
