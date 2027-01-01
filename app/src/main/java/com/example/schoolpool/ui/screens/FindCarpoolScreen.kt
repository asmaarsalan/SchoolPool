package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schoolpool.viewmodel.FindCarpoolViewModel
import androidx.compose.ui.Alignment
import com.example.schoolpool.ui.theme.SchoolPoolPlum
import com.example.schoolpool.ui.theme.SchoolPoolMint
import androidx.compose.ui.text.font.FontWeight
import com.example.schoolpool.ui.theme.SchoolPoolText
import com.example.schoolpool.data.model.RideOffer
@Composable
fun FindCarpoolScreen(
    onBackClick: () -> Unit,
    onRequestRideClick: (RideOffer) -> Unit,
    viewModel: FindCarpoolViewModel = viewModel()
) {
    val rideOffers = viewModel.rideOffers.collectAsState().value
    val validRideOffers = rideOffers.filter { ride ->
        (ride.morningAvailable && ride.morningLocation.isNotBlank()) ||
                (ride.afternoonAvailable && ride.afternoonLocation.isNotBlank())
    }
    val isLoading = viewModel.isLoading.collectAsState().value
    val errorMessage = viewModel.errorMessage.collectAsState().value

    LaunchedEffect(Unit) {
        viewModel.loadRideOffers()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        TextButton(
            onClick = onBackClick
        ) {
            Text("← Back to Dashboard")
        }
        Text(
            text = "Find a Carpool",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        when {
            isLoading -> {
                CircularProgressIndicator()
            }

            errorMessage != null -> {
                Text(
                    text = errorMessage,
                    color = MaterialTheme.colorScheme.error
                )
            }

            validRideOffers.isEmpty() -> {
                Text("No available rides found.")
            }
            else -> {
                validRideOffers.forEach { ride ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = SchoolPoolMint
                        )
                    )
                     {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Available Carpool",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = SchoolPoolPlum
                            )
                            Spacer(modifier = Modifier.height(8.dp))

                            if (ride.morningAvailable) {
                                Column {
                                    Text(
                                        text = "Morning Pickup",
                                        fontWeight = FontWeight.Bold,
                                        color = SchoolPoolPlum
                                    )

                                    Text(
                                        text = ride.morningLocation,
                                        color = SchoolPoolText
                                    )
                                }
                                Text(
                                    text = "Pickup Time",
                                    fontWeight = FontWeight.Bold,
                                    color = SchoolPoolPlum
                                )
                                Text(
                                    text = "8:15 AM",
                                    color = SchoolPoolText
                                )
                            }
                            if (ride.afternoonAvailable) {
                                Column {
                                    Text(
                                        text = "Afternoon Drop-off",
                                        fontWeight = FontWeight.Bold,
                                        color = SchoolPoolPlum
                                    )
                                    Text(
                                        text = ride.afternoonLocation,
                                        color = SchoolPoolText
                                    )
                                }
                                Text("Departure from School: 3:25 PM")
                            }
                            Text(
                                text = "Available Seats",
                                fontWeight = FontWeight.Bold,
                                color = SchoolPoolPlum
                            )
                            Text(
                                text = ride.availableSeats.toString(),
                                color = SchoolPoolText
                            )

                            Text(
                                text = "Days",
                                fontWeight = FontWeight.Bold,
                                color = SchoolPoolPlum
                            )
                            Text(
                                text = ride.availableDays.joinToString(", "),
                                color = SchoolPoolText
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            Button(
                                onClick = {
                                    onRequestRideClick(ride)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Request This Ride")
                            }

                        }
                    }
                }
            }
        }
    }
}
