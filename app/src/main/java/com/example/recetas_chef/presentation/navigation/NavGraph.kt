package com.example.recetas_chef.presentation.navigation
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.recetas_chef.presentation.screens.AddReviewScreen
import com.example.recetas_chef.presentation.screens.RecipeDetailScreen
import com.example.recetas_chef.presentation.screens.RecipeListScreen
@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.RecipeList.route,
        modifier = modifier
    ) {
        composable(route = Screen.RecipeList.route) {
            RecipeListScreen(
                onRecipeClick = { recipeId ->
                    navController.navigate(Screen.RecipeDetail.createRoute(recipeId))
                },
                onAddRecipeClick = {
                    navController.navigate(Screen.AddRecipe.route)
                }
            )
        }
        composable(
            route = Screen.RecipeDetail.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: -1
            RecipeDetailScreen(
                recipeId = recipeId,
                onBackClick = {
                    navController.popBackStack()
                },
                onAddReviewClick = { id ->
                    navController.navigate(Screen.AddReview.createRoute(id))
                }
            )
        }
        composable(
            route = Screen.AddReview.route,
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("recipeId") ?: -1
            AddReviewScreen(
                recipeId = recipeId,
                onBackClick = {
                    navController.popBackStack()
                },
                onReviewSuccess = {
                    navController.popBackStack() 
                }
            )
        }
        composable(route = Screen.AddRecipe.route) {
            com.example.recetas_chef.presentation.screens.AddRecipeScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
