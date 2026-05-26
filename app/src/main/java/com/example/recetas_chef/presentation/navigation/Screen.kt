package com.example.recetas_chef.presentation.navigation
sealed class Screen(val route: String) {
    object RecipeList : Screen("recipes_list")
    object RecipeDetail : Screen("recipes_detail/{recipeId}") {
        fun createRoute(recipeId: Int) = "recipes_detail/$recipeId"
    }
    object AddReview : Screen("add_review/{recipeId}") {
        fun createRoute(recipeId: Int) = "add_review/$recipeId"
    }
    object AddRecipe : Screen("add_recipe")
}
