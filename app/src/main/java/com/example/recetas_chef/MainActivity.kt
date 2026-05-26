package com.example.recetas_chef
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.recetas_chef.presentation.navigation.NavGraph
import com.example.recetas_chef.ui.theme.Recetas_ChefTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Recetas_ChefTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}