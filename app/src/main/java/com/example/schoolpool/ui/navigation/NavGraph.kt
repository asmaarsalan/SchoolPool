
package com.example.schoolpool.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.schoolpool.ui.screens.DashboardScreen
import com.example.schoolpool.ui.screens.DetailScreen
import com.example.schoolpool.ui.screens.HomeScreen
import com.example.schoolpool.ui.screens.LoginScreen
import com.example.schoolpool.ui.screens.RegisterScreen
import com.example.schoolpool.viewmodel.AuthViewModel
import com.example.schoolpool.viewmodel.FirestoreViewModel
import com.example.schoolpool.ui.screens.OfferRideScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object OfferRide : Screen("offerRide")
}

@Composable
fun SetupNavGraph(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    val authViewModel = AuthViewModel()
    val firestoreViewModel = FirestoreViewModel()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {

        // Public Home Screen
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        // Login Screen
        composable(Screen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) {
                            inclusive = true
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register.route)
                }
            )
        }

        // Registration Screen
        composable(Screen.Register.route) {
            RegisterScreen(
                authViewModel = authViewModel,
                firestoreViewModel = firestoreViewModel,
                onRegistrationSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Register.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Authenticated Parent Dashboard
        composable(Screen.Dashboard.route) {
            DashboardScreen(
                firestoreViewModel = firestoreViewModel,
                authViewModel = authViewModel,
                onLogout = {
                    navController.popBackStack(
                        Screen.Home.route,
                        inclusive = false
                    )
                },
                onOfferRideClick = {
                    navController.navigate(Screen.OfferRide.route)
                }
            )
        }
// offerRide
        composable(Screen.OfferRide.route) {
            OfferRideScreen()
        }

        // Temporary Detail Screen
        composable(Screen.Detail.route) {
            DetailScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}
