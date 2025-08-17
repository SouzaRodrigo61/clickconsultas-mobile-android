package io.clickconsultas.clickconsultasmobileandroid.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import io.clickconsultas.clickconsultasmobileandroid.features.auth.ui.AuthScreen
import io.clickconsultas.clickconsultasmobileandroid.features.home.ui.HomeScreen
import io.clickconsultas.clickconsultasmobileandroid.features.onboarding.ui.OnboardingScreen

@Composable
fun ClickConsultasNavGraph(
    navController: NavHostController,
    startDestination: String = Route.Onboarding.path
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Route.Onboarding.path) {
            OnboardingScreen(
                onNavigateToAuth = {
                    navController.navigate(Route.Auth.path) {
                        popUpTo(Route.Onboarding.path) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Route.Auth.path) {
            AuthScreen(
                onNavigateToHome = {
                    navController.navigate(Route.Home.path) {
                        popUpTo(Route.Auth.path) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Route.Home.path) {
            HomeScreen()
        }
        
        // Add more routes here as features are implemented
    }
}
