package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.model.Review
import com.example.recetas_chef.domain.repository.RecipeRepository
class AddReviewUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(recipeId: Int, reviewerName: String, comment: String, rating: Int): Review {
        return repository.addReview(recipeId, reviewerName, comment, rating)
    }
}
