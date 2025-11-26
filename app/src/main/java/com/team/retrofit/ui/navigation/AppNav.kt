package com.team.retrofit.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.team.retrofit.ui.screens.details.DetailScreen
import com.team.retrofit.ui.screens.home.HomeScreen

@Composable
fun AppNav() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home
    ) {
        composable<Screen.Home> {
            HomeScreen(navController)
        }
        composable<Screen.Detail> { entry ->
            val args = entry.toRoute<Screen.Detail>()
            DetailScreen(args = args, navController = navController)
        }
    }
}