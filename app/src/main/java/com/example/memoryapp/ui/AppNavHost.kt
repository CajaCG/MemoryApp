package com.example.memoryapp.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.memoryapp.data.AppDatabase
import com.example.memoryapp.ui.screens.*

@Composable
fun AppNavHost(navController: NavHostController, db: AppDatabase) {
    NavHost(navController = navController, startDestination = "main_menu") {
        composable("main_menu") {
            MainMenuScreen(navController)
        }

        // Login sin args
        composable("login") {
            LoginScreen(navController, db)
        }

        // Tutorial recibe playerId como argumento
        composable(
            route = "tutorial/{playerId}",
            arguments = listOf(navArgument("playerId") { type = NavType.IntType })
        ) { backStackEntry ->
            val playerId = backStackEntry.arguments?.getInt("playerId") ?: 1
            TutorialScreen(navController, playerId)
        }

        // Game recibe playerId como argumento
        composable(
            route = "game/{playerId}",
            arguments = listOf(navArgument("playerId") { type = NavType.IntType })
        ) { backStackEntry ->
            val playerId = backStackEntry.arguments?.getInt("playerId") ?: 1
            GameScreen(navController, db, playerId)
        }

        composable("scoreboard") {
            ScoreboardScreen(navController, db)
        }

        composable("geolocation") {
            GeolocationScreen(navController)
        }
    }
}
