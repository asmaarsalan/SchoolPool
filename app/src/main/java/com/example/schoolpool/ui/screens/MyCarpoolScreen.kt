package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schoolpool.viewmodel.MyCarpoolViewModel
import com.example.schoolpool.ui.theme.SchoolPoolPlum
import com.example.schoolpool.ui.theme.SchoolPoolMint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color




@Composable
fun MyCarpoolScreen(
    onBackClick: () -> Unit,
    viewModel: MyCarpoolViewModel = viewModel()
) {
    val rideOffers = viewModel.rideOffers.collectAsState().value
    val rideRequests = viewModel.rideRequests.collectAsState().value
    val acceptedRideRequests =
        viewModel.acceptedRideRequests.collectAsState().value
    val isLoading = viewModel.isLoading.collectAsState().value
    val errorMessage = viewModel.errorMessage.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.loadMyRideOffers()
        viewModel.loadAcceptedRideRequests()
        viewModel.loadMyRideRequests()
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

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF167C68),
                    shape = RoundedCornerShape(10.dp)
                )
                .padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "My Carpool",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        // MY RIDE OFFERS
        if (rideOffers.isNotEmpty()) {

            Text(
                text = "My Ride Offers",
                style = MaterialTheme.typography.titleLarge,
                color = SchoolPoolPlum
            )

            Spacer(modifier = Modifier.height(8.dp))

            rideOffers.forEach { ride ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SchoolPoolMint
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        if (ride.morningAvailable) {
                            Text("Morning Pickup: ${ride.morningLocation}")
                            Text("Pickup Time: 8:15 AM")
                        }

                        if (ride.afternoonAvailable) {
                            Text("Afternoon Drop-off: ${ride.afternoonLocation}")
                            Text("Departure from School: 3:25 PM")
                        }

                        Text("Available Seats: ${ride.availableSeats}")
                        Text("Days: ${ride.availableDays.joinToString(", ")}")
                    }
                }
            }
        }

        // ACCEPTED RIDE REQUESTS
        if (acceptedRideRequests.isNotEmpty()) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Accepted Ride Requests",
                style = MaterialTheme.typography.titleLarge,
                color = SchoolPoolPlum
            )

            Spacer(modifier = Modifier.height(8.dp))

            acceptedRideRequests.forEach { request ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SchoolPoolMint
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Commute: ${request.commuteType}")
                        Text("Pickup: ${request.pickupLocation}")

                        if (request.dropoffLocation.isNotBlank()) {
                            Text("Drop-off: ${request.dropoffLocation}")
                        }

                        Text("Seats Required: ${request.seatsRequired}")
                        Text("Days: ${request.requiredDays.joinToString(", ")}")
                        Text("Status: ${request.status}")
                    }
                }
            }
        }

        // MY RIDE REQUESTS
        if (rideRequests.isNotEmpty()) {

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "My Ride Requests",
                style = MaterialTheme.typography.titleLarge,
                color = SchoolPoolPlum
            )

            Spacer(modifier = Modifier.height(8.dp))

            rideRequests.forEach { request ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = SchoolPoolMint
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = "My Carpool Request",
                            style = MaterialTheme.typography.titleMedium,
                            color = SchoolPoolPlum
                        )

                        Text("Commute: ${request.commuteType}")
                        Text("Pickup: ${request.pickupLocation}")

                        if (request.dropoffLocation.isNotBlank()) {
                            Text("Drop-off: ${request.dropoffLocation}")
                        }

                        Text("Seats Required: ${request.seatsRequired}")
                        Text("Days: ${request.requiredDays.joinToString(", ")}")
                        Text("Status: ${request.status}")
                    }
                }
            }
        }

        if (!isLoading &&
            rideOffers.isEmpty() &&
            acceptedRideRequests.isEmpty() &&
            rideRequests.isEmpty()
        ) {
            Text("You don't have any carpool activity yet.")
        }
    }
}
