package com.example.bmicalculator.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.bmicalculator.presentation.ui.homescreen.HomeScreen
import com.example.bmicalculator.presentation.ui.resultscreen.ResultScreen

@Composable
fun AppNavGraph(navController: NavHostController,modifier: Modifier) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onCalculateClick = { height, weight, age, isMale ->
                    val bmi = weight / ((height * 30.48f / 100f) * (height * 30.48f / 100f)) // Convert ft to m
                    navController.navigate("result/${bmi}")
                }
            )
        }
        composable("result/{bmi}") { backStackEntry ->
            val bmi = backStackEntry.arguments?.getString("bmi")?.toFloatOrNull() ?: 0f
            ResultScreen(bmi = bmi, navController = navController)
        }
    }
}
