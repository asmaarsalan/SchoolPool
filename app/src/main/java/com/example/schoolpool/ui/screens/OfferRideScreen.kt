
package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schoolpool.viewmodel.LocationViewModel
import com.example.schoolpool.viewmodel.RideOfferViewModel
import com.example.schoolpool.data.model.RideOffer
@Composable
fun OfferRideScreen(
    onBackClick: () -> Unit
) {

    val locationViewModel: LocationViewModel = viewModel()
    val rideOfferViewModel: RideOfferViewModel = viewModel()

    val isSaving = rideOfferViewModel.isLoading.collectAsState().value
    val successMessage = rideOfferViewModel.successMessage.collectAsState().value
    val errorMessage = rideOfferViewModel.errorMessage.collectAsState().value

    val locations = locationViewModel.locations.collectAsState().value
    val isLoading = locationViewModel.isLoading.collectAsState().value
    val locationError = locationViewModel.errorMessage.collectAsState().value

    var morningSelected by remember { mutableStateOf(true) }
    var afternoonSelected by remember { mutableStateOf(false) }

    var morningLocation by remember { mutableStateOf("") }
    var afternoonLocation by remember { mutableStateOf("") }

    var showMorningSuggestions by remember { mutableStateOf(false) }
    var showAfternoonSuggestions by remember { mutableStateOf(false) }

    var availableSeats by remember { mutableStateOf("3") }
    var validationMessage by remember { mutableStateOf("") }

    var monday by remember { mutableStateOf(true) }
    var tuesday by remember { mutableStateOf(true) }
    var wednesday by remember { mutableStateOf(true) }
    var thursday by remember { mutableStateOf(true) }
    var friday by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        TextButton(
            onClick = onBackClick
        ) {
            Text("← Back to Dashboard")
        }

        Text(
            text = "Offer a Ride",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Select the school commute you can offer.")

        Text("Commute Availability")

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = morningSelected,
                onCheckedChange = { morningSelected = it }
            )
            Text("Morning (8:15 AM arrival)")
        }

        if (morningSelected) {

            Text("Morning Pickup Location")

            OutlinedTextField(
                value = morningLocation,
                onValueChange = {
                    morningLocation = it
                    showAfternoonSuggestions = false
                    showMorningSuggestions = it.length >= 3
                    if (it.length >= 3) {
                        locationViewModel.searchLocations(it)
                    }
                },
                label = { Text("Search pickup location") },
                modifier = Modifier.fillMaxWidth()
            )
            if (locationError != null) {
                Text(
                    text = locationError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
            Text(
                text = "Can't find your location? Enter your meeting point manually.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (isLoading) {
                CircularProgressIndicator()
            }

            if (showMorningSuggestions) {
                locations?.features?.forEach { feature ->

                    val properties = feature.properties
                    val coordinates = feature.geometry?.coordinates

                    val locationName = listOfNotNull(
                        properties?.name,
                        properties?.street,
                        properties?.city
                    ).distinct().joinToString(", ")

                    if (locationName.isNotBlank()) {
                        TextButton(
                            onClick = {
                                morningLocation = locationName
                                showMorningSuggestions = false
                            }
                        ) {
                            Text(locationName)
                        }
                    }
                }
            }
        }

            Divider()

            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(
                    checked = afternoonSelected,
                    onCheckedChange = { afternoonSelected = it }
                )
                Text("Afternoon (3:25 PM pickup)")
            }

            if (afternoonSelected) {

                Text("Afternoon Drop-off Location")

                OutlinedTextField(
                    value = afternoonLocation,
                    onValueChange = { afternoonLocation = it
                        showMorningSuggestions = false
                        showAfternoonSuggestions = it.length >= 3
                    if (it.length >= 3) {
                        locationViewModel.searchLocations(it)
                    }
                    },

                    label = { Text("Search drop-off location") },
                    modifier = Modifier.fillMaxWidth()
                )
                if (showAfternoonSuggestions) {
                    locations?.features?.forEach { feature ->

                        val properties = feature.properties

                        val locationName = listOfNotNull(
                            properties?.name,
                            properties?.street,
                            properties?.city
                        ).distinct().joinToString(", ")

                        if (locationName.isNotBlank()) {
                            TextButton(
                                onClick = {
                                    afternoonLocation = locationName
                                    showAfternoonSuggestions = false
                                }
                            ) {
                                Text(locationName)
                            }
                        }
                    }
                }
                if (locationError != null) {
                    Text(
                        text = locationError,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Text(
                    text = "Can't find your location? Enter your meeting point manually.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Divider()

            Text("Available Seats")

            OutlinedTextField(
                value = availableSeats,
                onValueChange = { availableSeats = it },
                label = { Text("Number of seats") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Available Days")

            val days = listOf(
                "Monday" to monday,
                "Tuesday" to tuesday,
                "Wednesday" to wednesday,
                "Thursday" to thursday,
                "Friday" to friday
            )
            val selectedDays = days
                .filter { it.second }
                .map { it.first }

            days.forEach { (day, selected) ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = selected,
                        onCheckedChange = {
                            when (day) {
                                "Monday" -> monday = it
                                "Tuesday" -> tuesday = it
                                "Wednesday" -> wednesday = it
                                "Thursday" -> thursday = it
                                "Friday" -> friday = it
                            }
                        }
                    )
                    Text(day)
                }
            }
            if (validationMessage.isNotBlank()) {
                Text(
                    text = validationMessage,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            successMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            errorMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Button(
                onClick = {

                    val seatCount = availableSeats.toIntOrNull()

                    if (seatCount == null || seatCount !in 1..7) {
                        validationMessage = "Please enter a valid number of seats (1–7)."
                    } else if (selectedDays.isEmpty()) {
                        validationMessage = "Please select at least one available day."
                    } else if (morningSelected && morningLocation.isBlank()) {
                        validationMessage = "Please enter a morning pickup location."
                    } else if (afternoonSelected && afternoonLocation.isBlank()) {
                        validationMessage = "Please enter an afternoon drop-off location."
                    } else {
                        validationMessage = ""

                        val rideOffer = RideOffer(
                            morningAvailable = morningSelected,
                            morningLocation = if (morningSelected) morningLocation else "",
                            afternoonAvailable = afternoonSelected,
                            afternoonLocation = if (afternoonSelected) afternoonLocation else "",
                            availableSeats = seatCount,
                            availableDays = selectedDays
                        )

                        rideOfferViewModel.publishRide(rideOffer)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = (morningSelected || afternoonSelected) && !isSaving
            ) {
                Text(
                    if (isSaving) "Publishing..." else "Publish Ride"
                )
            }
        }
    }

