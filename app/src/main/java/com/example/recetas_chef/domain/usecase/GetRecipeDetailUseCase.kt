package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.repository.RecipeRepository
class GetRecipeDetailUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(id: Int): Recipe {
        return repository.getRecipe(id)
    }
}
