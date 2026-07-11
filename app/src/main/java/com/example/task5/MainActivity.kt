package com.example.task5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RecipeFinderApp()
        }
    }
}


@Composable
fun RecipeFinderApp() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }

        composable("signup") {
            SignUpScreen(navController)
        }

        composable("home") {
            HomeScreen(navController)
        }

        composable("search/{category}") { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "All"
            SearchResultsScreen(navController, category)
        }

        composable("details/{recipeName}") { backStackEntry ->
            val recipeName = backStackEntry.arguments?.getString("recipeName") ?: "Recipe"
            RecipeDetailsScreen(navController, recipeName)
        }

        composable("favorites") {
            FavoritesScreen(navController)
        }
    }
}