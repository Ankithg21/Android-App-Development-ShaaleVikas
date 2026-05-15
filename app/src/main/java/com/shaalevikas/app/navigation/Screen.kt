package com.shaalevikas.app.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Login : Screen("login")
    data object Signup : Screen("signup")
    data object Home : Screen("home")
    data object Details : Screen("details/{needId}") {
        fun createRoute(needId: String) = "details/$needId"
    }
    data object Admin : Screen("admin")
    data object HallOfFame : Screen("hall_of_fame")
    data object Gallery : Screen("gallery")
    data object Profile : Screen("profile")
}
