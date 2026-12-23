package com.finova.banking.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.finova.banking.presentation.auth.LoginScreen
import com.finova.banking.presentation.splash.SplashScreen

@Composable
fun FinovaNavigation() {
    //Creates and remembers the navigation controller.
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.SPLASH
    ) {
        //Navigate to SplashScreen
        composable(Screen.SPLASH) {
            SplashScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.LOGIN) {
                        popUpTo(Screen.SPLASH) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Screen.LOGIN) {
            LoginScreen()
        }
    }
}