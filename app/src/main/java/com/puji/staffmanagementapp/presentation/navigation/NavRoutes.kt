package com.puji.staffmanagementapp.presentation.navigation

/**
 * Navigation destinations for the application.
 */
sealed class NavRoute(val route: String) {
    data object Login : NavRoute("login")
    data object StaffDirectory : NavRoute("staff_directory/{$TOKEN_ARG}") {
        fun createRoute(token: String): String = "staff_directory/$token"
    }

    companion object {
        const val TOKEN_ARG = "token"
    }
}
