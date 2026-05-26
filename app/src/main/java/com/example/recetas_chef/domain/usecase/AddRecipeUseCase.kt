package com.example.recetas_chef.domain.usecase
import com.example.recetas_chef.domain.model.Recipe
import com.example.recetas_chef.domain.repository.RecipeRepository
class AddRecipeUseCase(private val repository: RecipeRepository) {
    suspend operator fun invoke(
        title: String,
        description: String,
        ingredients: String,
        steps: String,
        category: String,
        preparationTime: Int,
        imageUrl: String?
    ): Recipe {
        if (title.isBlank() || description.isBlank() || ingredients.isBlank() || steps.isBlank() || category.isBlank() || preparationTime <= 0) {
            throw IllegalArgumentException("Todos los campos obligatorios deben ser completados correctamente")
        }
        return repository.addRecipe(
            title = title,
            description = description,
            ingredients = ingredients,
            steps = steps,
            category = category,
            preparationTime = preparationTime,
            imageUrl = imageUrl
        )
    }
}
