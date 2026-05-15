package com.shaalevikas.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.shaalevikas.app.presentation.screens.AdminPanelScreen
import com.shaalevikas.app.presentation.screens.GalleryScreen
import com.shaalevikas.app.presentation.screens.HallOfFameScreen
import com.shaalevikas.app.presentation.screens.HomeScreen
import com.shaalevikas.app.presentation.screens.LoginScreen
import com.shaalevikas.app.presentation.screens.NeedDetailScreen
import com.shaalevikas.app.presentation.screens.ProfileScreen
import com.shaalevikas.app.presentation.screens.SignupScreen
import com.shaalevikas.app.presentation.screens.SplashScreen

@Composable
fun ShaaleVikasNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onAuthenticated = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onUnauthenticated = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onSignup = { navController.navigate(Screen.Signup.route) }
            )
        }
        composable(Screen.Signup.route) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onLogin = { navController.popBackStack() }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onOpenDetails = { navController.navigate(Screen.Details.createRoute(it)) },
                onOpenAdmin = { navController.navigate(Screen.Admin.route) },
                onOpenHall = { navController.navigate(Screen.HallOfFame.route) },
                onOpenGallery = { navController.navigate(Screen.Gallery.route) },
                onOpenProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(
            route = Screen.Details.route,
            arguments = listOf(navArgument("needId") { type = NavType.StringType })
        ) {
            NeedDetailScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Admin.route) {
            AdminPanelScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.HallOfFame.route) {
            HallOfFameScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
