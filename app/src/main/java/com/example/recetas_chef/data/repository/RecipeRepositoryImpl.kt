package com.example.recetas_chef.data.repository
import com.example.recetas_chef.data.mapper.toDomain
import com.example.recetas_chef.data.remote.AddReviewRequest
import com.example.recetas_chef.data.remote.ApiService
import com.example.recetas_chef.data.remote.RetrofitInstance
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.model.Review
import com.example.recetas_chef.domain.repository.RecipeRepository
class RecipeRepositoryImpl(
    private val apiService: ApiService = RetrofitInstance.api
) : RecipeRepository {
    override suspend fun getRecipes(): List<Recipe> {
        return apiService.getRecipes().map { it.toDomain() }
    }
    override suspend fun addRecipe(
        title: String,
        description: String,
        ingredients: String,
        steps: String,
        category: String,
        preparationTime: Int,
        imageUrl: String?
    ): Recipe {
        val request = com.example.recetas_chef.data.dto.RecipeRequestDto(
            title = title,
            description = description,
            ingredients = ingredients,
            steps = steps,
            category = category,
            preparationTime = preparationTime,
            imageUrl = imageUrl
        )
        return apiService.addRecipe(request).toDomain()
    }
    override suspend fun getRecipe(id: Int): Recipe {
        return apiService.getRecipe(id).toDomain()
    }
    override suspend fun addReview(
        recipeId: Int,
        reviewerName: String,
        comment: String,
        rating: Int
    ): Review {
        val request = AddReviewRequest(
            reviewer_name = reviewerName,
            comment = comment,
            rating = rating
        )
        return apiService.addReview(recipeId, request).toDomain()
    }
    override suspend fun getRecipeStats(recipeId: Int): RecipeStats {
        return apiService.getStats(recipeId).toDomain()
    }
    override suspend fun incrementPreparationCount(recipeId: Int): Boolean {
        return try {
            apiService.incrementPreparationCount(recipeId)
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}
