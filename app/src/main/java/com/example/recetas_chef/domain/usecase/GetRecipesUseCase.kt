package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.repository.RecipeRepository
class GetRecipesUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(): List<Recipe> {
        return repository.getRecipes()
    }
}
