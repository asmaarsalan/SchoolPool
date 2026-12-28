
package com.example.schoolpool.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.schoolpool.ui.screens.DetailScreen
import com.example.schoolpool.ui.screens.HomeScreen
import com.example.schoolpool.ui.screens.LoginScreen
import com.example.schoolpool.ui.screens.RegisterScreen
import com.example.schoolpool.viewmodel.AuthViewModel
import com.example.schoolpool.viewmodel.FirestoreViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail")
    object Login : Screen("login")
    object Register : Screen("register")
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

        composable(Screen.Home.route) {
            HomeScreen(
                firestoreViewModel = firestoreViewModel,

                onNavigateToDetail = {
                    navController.navigate(Screen.Detail.route)
                },
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route)
                }
            )
        }

        composable(Screen.Detail.route) {
            DetailScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Screen.Home.route) {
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

        composable(Screen.Register.route) {
            RegisterScreen(
                authViewModel = authViewModel,
                firestoreViewModel = firestoreViewModel,
                onRegistrationSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}
