package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schoolpool.viewmodel.BrowseRideRequestsViewModel
import com.example.schoolpool.ui.theme.SchoolPoolPlum
import com.example.schoolpool.ui.theme.SchoolPoolMint

@Composable
fun BrowseRideRequestsScreen(
    onBackClick: () -> Unit,
    browseRideRequestsViewModel: BrowseRideRequestsViewModel = viewModel()
) {

    val rideRequests by browseRideRequestsViewModel.rideRequests.collectAsState()
    val isLoading by browseRideRequestsViewModel.isLoading.collectAsState()
    val errorMessage by browseRideRequestsViewModel.errorMessage.collectAsState()
    val successMessage by browseRideRequestsViewModel.successMessage.collectAsState()
    val isAccepting by browseRideRequestsViewModel.isAccepting.collectAsState()

    var showSuccessDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(successMessage) {
        if (successMessage.isNotBlank()) {
            showSuccessDialog = true
        }
    }
    LaunchedEffect(Unit) {
        browseRideRequestsViewModel.loadRideRequests()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        TextButton(onClick = onBackClick) {
            Text("← Back to Dashboard")
        }
        Text(
            text = "Available Ride Requests",
            style = MaterialTheme.typography.headlineMedium,
            color = SchoolPoolPlum
        )


        if (errorMessage.isNotBlank()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
            }

            errorMessage.isNotBlank() -> {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
            }

            rideRequests.isEmpty() -> {
                Text("No pending ride requests available.")
            }

            else -> {
                rideRequests.forEach { ride ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = SchoolPoolMint
                        )
                    )  {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Text(
                                text = when (ride.commuteType) {
                                    "Morning" -> "Morning Carpool Request"
                                    "Afternoon" -> "Afternoon Carpool Request"
                                    "Both" -> "Morning & Afternoon Carpool Request"
                                    else -> "Carpool Request"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                color = SchoolPoolPlum
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text("Pickup: ${ride.pickupLocation}")

                            Text("Drop-off: ${ride.dropoffLocation}")

                            Text("Seats Required: ${ride.seatsRequired}")

                            Text(
                                text = "Days: ${ride.requiredDays.joinToString(", ")}"
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = "Status: ${ride.status}",
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = {
                                    browseRideRequestsViewModel.acceptRequest(ride.id)
                                },
                                enabled = !isAccepting,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = if (isAccepting) "Accepting..." else "Accept Request"
                                )
                            }
                        }
                    }
                }
            }
        }
        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = {
                    showSuccessDialog = false
                },
                title = {
                    Text("Request Accepted!")
                },
                text = {
                    Text(
                        "You have successfully accepted this carpool request."
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showSuccessDialog = false
                        }
                    ) {
                        Text("OK")
                    }
                }
            )
        }
    }
}