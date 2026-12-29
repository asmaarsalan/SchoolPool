
package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.schoolpool.data.firebase.Parent
import com.example.schoolpool.viewmodel.AuthViewModel
import com.example.schoolpool.viewmodel.FirestoreViewModel

@Composable
fun DashboardScreen(
    firestoreViewModel: FirestoreViewModel,
    authViewModel: AuthViewModel,
    onLogout: () -> Unit,
    onOfferRideClick: () -> Unit
) {
    var parent by remember { mutableStateOf<Parent?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        firestoreViewModel.getParents(
            onSuccess = { retrievedParent ->
                parent = retrievedParent
                isLoading = false
            },
            onFailure = { exception ->
                errorMessage = exception.message
                    ?: "Unable to load parent profile."
                isLoading = false
            }
        )
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "SchoolPool",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(24.dp))

            when {
                isLoading -> {
                    CircularProgressIndicator()
                    Text("Loading your dashboard...")
                }

                errorMessage.isNotEmpty() -> {
                    Text(
                        text = errorMessage,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                parent != null -> {
                    Text(
                        text = "Welcome, ${parent!!.firstName}!",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(24.dp))


                    Text(
                        text = "Your Parent Dashboard",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    if (parent!!.offeringRide) {
                        Button(
                            onClick = onOfferRideClick,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Offer a Ride")
                        }
                    }

                    if (parent!!.lookingForRide) {
                        Button(
                            onClick = {
                                // Find Carpool navigation will be connected next
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Find a Carpool")
                        }
                    }

                    if (parent!!.offeringRide || parent!!.lookingForRide) {
                        OutlinedButton(
                            onClick = {
                                // My Carpool navigation will be connected next
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("My Carpool")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            OutlinedButton(
                onClick = {
                    authViewModel.signOut()
                    onLogout()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Logout")
            }
        }
    }
}

