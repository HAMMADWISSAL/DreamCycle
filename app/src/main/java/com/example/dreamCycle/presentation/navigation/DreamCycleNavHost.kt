package com.example.dreamcycle.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dreamcycle.presentation.auth.AuthenticationScreen
import com.example.dreamcycle.presentation.screens.dashboard.DashboardScreen
import com.example.dreamcycle.presentation.screens.MainScreen
import com.example.dreamcycle.presentation.screens.OnboardingScreen
import com.example.dreamcycle.presentation.screens.SplashScreen

@Composable
fun DreamCycleNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController = navController)
        }
        composable("onboarding") {
            OnboardingScreen(navController = navController)
        }
        composable("auth") {
            AuthenticationScreen(navController = navController)
        }
        composable("main") {
            MainScreen(navController = navController)
        }
        composable("dashboard") {
            DashboardScreen()
        }
    }
}