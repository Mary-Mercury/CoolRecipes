package com.example.coolrecipes.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        startDestination = "main",
        navController = navController
    ) {
        composable("main") {
            MainScreen(navController)
        }
        composable(
            route = "detail{detailId}",
            arguments = listOf(
                navArgument("detailId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val recipeId = backStackEntry.arguments?.getInt("detailId") ?: return@composable
            RecipeDetailScreen(
                navController = navController,
                recipeId = recipeId
            )
        }
    }
}