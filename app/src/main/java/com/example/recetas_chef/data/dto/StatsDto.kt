package com.example.recetas_chef.data.dto
import com.google.gson.annotations.SerializedName
data class StatsDto(
    @SerializedName("promedio_puntuacion") val averageRating: Double,
    @SerializedName("cantidad_opiniones") val reviewCount: Int,
    @SerializedName("cantidad_preparacion") val preparationCount: Int
)
