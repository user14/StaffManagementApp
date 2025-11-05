package com.puji.staffmanagementapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.puji.staffmanagementapp.presentation.login.LoginScreen
import com.puji.staffmanagementapp.presentation.staff.StaffDirectoryScreen

/**
 * Centralized navigation host for the Staff Management App.
 */
@Composable
fun StaffNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = NavRoute.Login.route
    ) {
        composable(route = NavRoute.Login.route) {
            LoginScreen(onNavigateToDirectory = { token ->
                navController.navigate(NavRoute.StaffDirectory.createRoute(token)) {
                    popUpTo(NavRoute.Login.route) { inclusive = true }
                }
            })
        }
        composable(
            route = NavRoute.StaffDirectory.route,
            arguments = listOf(
                navArgument(NavRoute.TOKEN_ARG) { type = NavType.StringType }
            )
        ) {
            StaffDirectoryScreen()
        }
    }
}
