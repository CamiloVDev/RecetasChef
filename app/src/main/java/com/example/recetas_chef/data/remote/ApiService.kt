package com.example.recetas_chef.data.remote
import com.example.recetas_chef.data.dto.RecipeDto
import com.example.recetas_chef.data.dto.ReviewDto
import com.example.recetas_chef.data.dto.StatsDto
import com.google.gson.annotations.SerializedName
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
data class AddReviewRequest(
    @SerializedName("nombre_comensal") val reviewer_name: String,
    @SerializedName("comentario") val comment: String,
    @SerializedName("puntuacion") val rating: Int
)
interface ApiService {
    @GET("recipes")
    suspend fun getRecipes(): List<RecipeDto>
    @POST("recipes")
    suspend fun addRecipe(@Body request: com.example.recetas_chef.data.dto.RecipeRequestDto): RecipeDto
    @GET("recipes/{id}")
    suspend fun getRecipe(@Path("id") id: Int): RecipeDto
    @GET("recipes/{id}/reviews")
    suspend fun getReviews(@Path("id") id: Int): List<ReviewDto>
    @POST("recipes/{id}/reviews")
    suspend fun addReview(
        @Path("id") id: Int,
        @Body request: AddReviewRequest
    ): ReviewDto
    @GET("recipes/{id}/stats")
    suspend fun getStats(@Path("id") id: Int): StatsDto
    @PUT("recipes/{id}/cooked")
    suspend fun incrementPreparationCount(@Path("id") id: Int): Map<String, Any>
}
