package com.example.recetas_chef.data.dto
import com.google.gson.annotations.SerializedName
data class RecipeDto(
    @SerializedName("id") val id: Int,
    @SerializedName("titulo") val title: String,
    @SerializedName("descripcion") val description: String,
    @SerializedName("ingredientes") val ingredients: String,
    @SerializedName("pasos") val steps: String,
    @SerializedName("categoria") val category: String,
    @SerializedName("tiempo_preparacion") val preparationTime: Int,
    @SerializedName("url_imagen") val imageUrl: String?,
    @SerializedName("cantidad_preparacion") val preparationCount: Int,
    @SerializedName("promedio_puntuacion") val averageRating: Double,
    @SerializedName("cantidad_opiniones") val reviewCount: Int,
    @SerializedName("reviews") val reviews: List<ReviewDto>?
)
