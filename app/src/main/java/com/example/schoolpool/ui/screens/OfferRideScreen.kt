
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

@Composable
fun OfferRideScreen() {

    val locationViewModel: LocationViewModel = viewModel()

    val locations = locationViewModel.locations.collectAsState().value
    val isLoading = locationViewModel.isLoading.collectAsState().value

    var morningSelected by remember { mutableStateOf(true) }
    var afternoonSelected by remember { mutableStateOf(false) }

    var morningLocation by remember { mutableStateOf("") }
    var afternoonLocation by remember { mutableStateOf("") }

    var morningLocationType by remember { mutableStateOf("Intersection") }
    var afternoonLocationType by remember { mutableStateOf("Intersection") }

    var availableSeats by remember { mutableStateOf("3") }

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

            Text("Choose location type")

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = morningLocationType == "Intersection",
                    onClick = { morningLocationType = "Intersection" }
                )
                Text("Intersection")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = morningLocationType == "Bus Stop",
                    onClick = { morningLocationType = "Bus Stop" }
                )
                Text("Bus Stop")
            }

            OutlinedTextField(
                value = morningLocation,
                onValueChange = {
                    morningLocation = it

                    if (it.length >= 3) {
                        locationViewModel.searchLocations(it)
                    }
                },
                label = { Text("Search pickup location") },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = "Can't find your location? Enter your meeting point manually.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (isLoading) {
                CircularProgressIndicator()
            }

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
                        }
                    ) {
                        Text(locationName)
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

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = afternoonLocationType == "Intersection",
                    onClick = { afternoonLocationType = "Intersection" }
                )
                Text("Intersection")
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = afternoonLocationType == "Bus Stop",
                    onClick = { afternoonLocationType = "Bus Stop" }
                )
                Text("Bus Stop")
            }

            OutlinedTextField(
                value = afternoonLocation,
                onValueChange = { afternoonLocation = it },
                label = { Text("Search drop-off location") },
                modifier = Modifier.fillMaxWidth()
            )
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

        Button(
            onClick = {
                // Firestore saving will be connected next
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = morningSelected || afternoonSelected
        ) {
            Text("Publish Ride")
        }
    }
}
