package com.example.recetas_chef.domain.model
data class Review(
    val id: Int,
    val recipeId: Int,
    val reviewerName: String,
    val comment: String,
    val rating: Int
)
