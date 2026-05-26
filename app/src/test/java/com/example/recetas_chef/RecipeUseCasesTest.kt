package com.example.recetas_chef
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.model.RecipeStats
import com.example.recetas_chef.domain.model.Review
import com.example.recetas_chef.domain.repository.RecipeRepository
import com.example.recetas_chef.domain.usecase.AddReviewUseCase
import com.example.recetas_chef.domain.usecase.GetRecipeDetailUseCase
import com.example.recetas_chef.domain.usecase.GetRecipeStatsUseCase
import com.example.recetas_chef.domain.usecase.GetRecipesUseCase
import com.example.recetas_chef.domain.usecase.IncrementPreparationCountUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
class RecipeUseCasesTest {
    private lateinit var fakeRepository: FakeRecipeRepository
    private lateinit var getRecipesUseCase: GetRecipesUseCase
    private lateinit var getRecipeDetailUseCase: GetRecipeDetailUseCase
    private lateinit var addReviewUseCase: AddReviewUseCase
    private lateinit var getRecipeStatsUseCase: GetRecipeStatsUseCase
    private lateinit var incrementPreparationCountUseCase: IncrementPreparationCountUseCase
    @Before
    fun setUp() {
        fakeRepository = FakeRecipeRepository()
        getRecipesUseCase = GetRecipesUseCase(fakeRepository)
        getRecipeDetailUseCase = GetRecipeDetailUseCase(fakeRepository)
        addReviewUseCase = AddReviewUseCase(fakeRepository)
        getRecipeStatsUseCase = GetRecipeStatsUseCase(fakeRepository)
        incrementPreparationCountUseCase = IncrementPreparationCountUseCase(fakeRepository)
    }
    @Test
    fun `getRecipesUseCase returns all recipes from repository`() = runBlocking {
        val recipes = getRecipesUseCase()
        assertEquals(2, recipes.size)
        assertEquals("Tacos", recipes[0].title)
    }
    @Test
    fun `getRecipeDetailUseCase returns correct recipe details`() = runBlocking {
        val recipe = getRecipeDetailUseCase(1)
        assertEquals("Tacos", recipe.title)
        assertEquals("Almuerzo", recipe.category)
    }
    @Test
    fun `addReviewUseCase inserts new review successfully`() = runBlocking {
        val newReview = addReviewUseCase(1, "Juan", "Excelente receta", 5)
        assertEquals("Juan", newReview.reviewerName)
        assertEquals(5, newReview.rating)
        val recipe = getRecipeDetailUseCase(1)
        assertEquals(1, recipe.reviews.size)
        assertEquals("Juan", recipe.reviews[0].reviewerName)
    }
    @Test
    fun `validar calculo de puntuacion promedio`() = runBlocking {
        addReviewUseCase(1, "Usuario 1", "No me gustó", 1)
        addReviewUseCase(1, "Usuario 2", "Estuvo bien", 3)
        addReviewUseCase(1, "Usuario 3", "Me encantó", 5)
        val stats = getRecipeStatsUseCase(1)
        assertEquals("El cálculo del promedio de puntuación es incorrecto", 3.0, stats.averageRating, 0.01)
        assertEquals("El número de opiniones registradas es incorrecto", 3, stats.reviewCount)
    }
    @Test
    fun `incrementPreparationCountUseCase increases count successfully`() = runBlocking {
        val success = incrementPreparationCountUseCase(1)
        assertTrue(success)
        val stats = getRecipeStatsUseCase(1)
        assertEquals(6, stats.preparationCount)
    }
}
class FakeRecipeRepository : RecipeRepository {
    private val recipes = mutableListOf(
        Recipe(1, "Tacos", "Tacos de carne", "Tortillas\nCarne", "Paso 1\nPaso 2", "Almuerzo", 20, null, 5, 0.0, 0, emptyList()),
        Recipe(2, "Helado", "Helado de fresa", "Fresas\nCrema", "Paso 1", "Postres", 10, null, 2, 0.0, 0, emptyList())
    )
    private val reviews = mutableListOf<Review>()
    override suspend fun getRecipes(): List<Recipe> = recipes
    override suspend fun addRecipe(
        title: String,
        description: String,
        ingredients: String,
        steps: String,
        category: String,
        preparationTime: Int,
        imageUrl: String?
    ): Recipe {
        val newRecipe = Recipe(
            id = recipes.size + 1,
            title = title,
            description = description,
            ingredients = ingredients,
            steps = steps,
            category = category,
            preparationTime = preparationTime,
            imageUrl = imageUrl,
            preparationCount = 0,
            averageRating = 0.0,
            reviewCount = 0,
            reviews = emptyList()
        )
        recipes.add(newRecipe)
        return newRecipe
    }
    override suspend fun getRecipe(id: Int): Recipe {
        val recipe = recipes.find { it.id == id } ?: throw Exception("Receta no encontrada")
        val recipeReviews = reviews.filter { it.recipeId == id }
        val avgRating = if (recipeReviews.isEmpty()) 0.0 else recipeReviews.map { it.rating }.average()
        return recipe.copy(reviews = recipeReviews, averageRating = avgRating, reviewCount = recipeReviews.size)
    }
    override suspend fun addReview(recipeId: Int, reviewerName: String, comment: String, rating: Int): Review {
        val newReview = Review(reviews.size + 1, recipeId, reviewerName, comment, rating)
        reviews.add(newReview)
        return newReview
    }
    override suspend fun getRecipeStats(recipeId: Int): RecipeStats {
        val recipe = recipes.find { it.id == recipeId } ?: throw Exception("Receta no encontrada")
        val recipeReviews = reviews.filter { it.recipeId == recipeId }
        val avgRating = if (recipeReviews.isEmpty()) 0.0 else recipeReviews.map { it.rating }.average()
        return RecipeStats(avgRating, recipeReviews.size, recipe.preparationCount)
    }
    override suspend fun incrementPreparationCount(recipeId: Int): Boolean {
        val index = recipes.indexOfFirst { it.id == recipeId }
        if (index != -1) {
            val recipe = recipes[index]
            recipes[index] = recipe.copy(preparationCount = recipe.preparationCount + 1)
            return true
        }
        return false
    }
}
