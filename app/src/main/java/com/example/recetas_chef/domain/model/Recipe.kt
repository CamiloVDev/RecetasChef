package com.example.recetas_chef.domain.model
data class Recipe(
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: String,
    val steps: String,
    val category: String,
    val preparationTime: Int,
    val imageUrl: String?,
    val preparationCount: Int,
    val averageRating: Double,
    val reviewCount: Int,
    val reviews: List<Review> = emptyList()
)
