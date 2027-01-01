
package com.example.schoolpool.ui.navigation
import com.example.schoolpool.ui.screens.OfferRideScreen
import com.example.schoolpool.ui.screens.FindCarpoolScreen
import com.example.schoolpool.ui.screens.MyCarpoolScreen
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
import com.google.firebase.auth.FirebaseAuth
import com.example.schoolpool.ui.screens.RequestRideScreen
import com.example.schoolpool.ui.screens.BrowseRideRequestsScreen
import com.example.schoolpool.data.model.RideOffer
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Detail : Screen("detail")
    object Login : Screen("login")
    object Register : Screen("register")
    object Dashboard : Screen("dashboard")
    object OfferRide : Screen("offerRide")

    object FindCarpool : Screen("findCarpool")

    object MyCarpool : Screen("myCarpool")
    data object RequestRide : Screen("request_ride")

    data object BrowseRideRequests : Screen("browse_ride_requests")}

@Composable
fun SetupNavGraph(modifier: Modifier = Modifier) {

    val navController = rememberNavController()
    val selectedRideOffer = remember {
        mutableStateOf<RideOffer?>(null)
    }

    val authViewModel = AuthViewModel()
    val firestoreViewModel = FirestoreViewModel()

    NavHost(
        navController = navController,
        startDestination = if (FirebaseAuth.getInstance().currentUser != null) {
            Screen.Dashboard.route
        } else {
            Screen.Home.route
        },        modifier = modifier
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
                    navController.navigate(Screen.Home.route) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onOfferRideClick = {
                    navController.navigate(Screen.OfferRide.route)
                },
                onBrowseRideRequestsClick = {
                    navController.navigate(Screen.BrowseRideRequests.route)
                },
                onFindCarpoolClick = {
                    navController.navigate(Screen.FindCarpool.route)
                },
                onRequestRideClick = {
                    navController.navigate(Screen.RequestRide.route)
                },
                onMyCarpoolClick = {
                    navController.navigate(Screen.MyCarpool.route)
                }
            )
        }
// offerRide
        composable(Screen.OfferRide.route) {
            OfferRideScreen(
                onBackClick = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Dashboard.route) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Screen.FindCarpool.route) {
            FindCarpoolScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onRequestRideClick = { rideOffer ->
                    selectedRideOffer.value = rideOffer
                    navController.navigate(Screen.RequestRide.route)
                }
            )
        }
        composable(Screen.MyCarpool.route) {
            MyCarpoolScreen(
                onBackClick = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Dashboard.route) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Screen.RequestRide.route) {
            RequestRideScreen(
                onBackClick = {
                    navController.popBackStack()
                },
                onRequestPublished = {
                    navController.navigate(Screen.MyCarpool.route) {
                        popUpTo(Screen.RequestRide.route) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                selectedRideOffer = selectedRideOffer.value
            )
        }
        composable(Screen.BrowseRideRequests.route) {
            BrowseRideRequestsScreen(
                onBackClick = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Dashboard.route) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                }
            )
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
