package com.example.recetas_chef.data.dto
import com.google.gson.annotations.SerializedName
data class ReviewDto(
    @SerializedName("id") val id: Int,
    @SerializedName("receta_id") val recipeId: Int,
    @SerializedName("nombre_comensal") val reviewerName: String,
    @SerializedName("comentario") val comment: String,
    @SerializedName("puntuacion") val rating: Int
)
