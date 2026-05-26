package com.example.recetas_chef.data.mapper
import com.example.recetas_chef.data.dto.RecipeDto
import com.example.recetas_chef.data.dto.ReviewDto
import com.example.recetas_chef.data.dto.StatsDto
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.model.Review
fun ReviewDto.toDomain(): Review {
    return Review(
        id = this.id,
        recipeId = this.recipeId,
        reviewerName = this.reviewerName,
        comment = this.comment,
        rating = this.rating
    )
}
fun RecipeDto.toDomain(): Recipe {
    return Recipe(
        id = this.id,
        title = this.title,
        description = this.description,
        ingredients = this.ingredients,
        steps = this.steps,
        category = this.category,
        preparationTime = this.preparationTime,
        imageUrl = this.imageUrl,
        preparationCount = this.preparationCount,
        averageRating = this.averageRating,
        reviewCount = this.reviewCount,
        reviews = this.reviews?.map { it.toDomain() } ?: emptyList()
    )
}
fun StatsDto.toDomain(): RecipeStats {
    return RecipeStats(
        averageRating = this.averageRating,
        reviewCount = this.reviewCount,
        preparationCount = this.preparationCount
    )
}
