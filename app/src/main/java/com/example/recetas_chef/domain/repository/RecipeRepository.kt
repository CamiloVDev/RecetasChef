package com.example.recetas_chef.domain.repository
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.model.Review
interface RecipeRepository {
    suspend fun getRecipes(): List<Recipe>
    suspend fun addRecipe(
        title: String,
        description: String,
        ingredients: String,
        steps: String,
        category: String,
        preparationTime: Int,
        imageUrl: String?
    ): Recipe
    suspend fun getRecipe(id: Int): Recipe
    suspend fun addReview(recipeId: Int, reviewerName: String, comment: String, rating: Int): Review
    suspend fun getRecipeStats(recipeId: Int): RecipeStats
    suspend fun incrementPreparationCount(recipeId: Int): Boolean
}
