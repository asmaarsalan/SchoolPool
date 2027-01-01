package com.example.schoolpool.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.schoolpool.data.model.RideRequest
import com.example.schoolpool.viewmodel.RideRequestViewModel
import com.example.schoolpool.data.model.RideOffer

@Composable
fun RequestRideScreen(
    onBackClick: () -> Unit,
    onRequestPublished: () -> Unit,
    selectedRideOffer: RideOffer? = null,
    requestViewModel: RideRequestViewModel = viewModel()
) {
    var commuteType by remember(selectedRideOffer) {
        mutableStateOf(
            when {
                selectedRideOffer?.morningAvailable == true &&
                        selectedRideOffer.afternoonAvailable -> "Both"

                selectedRideOffer?.afternoonAvailable == true -> "Afternoon"

                else -> "Morning"
            }
        )
    }

    var pickupLocation by remember(selectedRideOffer) {
        mutableStateOf(selectedRideOffer?.morningLocation ?: "")
    }

    var dropoffLocation by remember(selectedRideOffer) {
        mutableStateOf(
            selectedRideOffer?.afternoonLocation
                ?.takeIf { it.isNotBlank() }
                ?: selectedRideOffer?.schoolName
                ?: ""
        )
    }

    var seatsRequired by remember { mutableIntStateOf(1) }
    var validationMessage by remember {
        mutableStateOf("")
    }

    val days = listOf(
        "Monday", "Tuesday", "Wednesday",
        "Thursday", "Friday"
    )

    val selectedDays = remember(selectedRideOffer) {
        mutableStateListOf<String>().apply {
            addAll(selectedRideOffer?.availableDays ?: emptyList())
        }
    }

    val isLoading by requestViewModel.isLoading.collectAsState()
    val successMessage by requestViewModel.successMessage.collectAsState()
    val errorMessage by requestViewModel.errorMessage.collectAsState()

    var showSuccessDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(successMessage) {
        if (successMessage.isNotBlank()) {
            showSuccessDialog = true
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        TextButton(
            onClick = onBackClick
        ) {
            Text("← Back")
        }
        Text(
            text = "Request a Carpool",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Which commute do you need?",
            style = MaterialTheme.typography.titleMedium
        )

        listOf("Morning", "Afternoon", "Both").forEach { option ->

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = commuteType == option,
                    onClick = { commuteType = option }
                )

                Text(text = option)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Pickup Location",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = pickupLocation,
            onValueChange = { pickupLocation = it },
            label = { Text("Enter pickup location") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))
        if (commuteType != "Morning") {
            Text(
                text = "Drop-off Location",
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedTextField(
                value = dropoffLocation,
                onValueChange = { dropoffLocation = it },
                label = { Text("Enter drop-off location") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Number of Seats Required",
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = {
                    if (seatsRequired > 1) seatsRequired--
                },
                enabled = seatsRequired > 1
            ) {
                Text("-")
            }

            Text(
                text = seatsRequired.toString(),
                modifier = Modifier.padding(horizontal = 20.dp),
                style = MaterialTheme.typography.titleMedium
            )

            OutlinedButton(
                onClick = {
                    if (seatsRequired < 7) seatsRequired++
                },
                enabled = seatsRequired < 7
            ) {
                Text("+")
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Required Days",
            style = MaterialTheme.typography.titleMedium
        )

        days.forEach { day ->

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = day in selectedDays,
                    onCheckedChange = { checked ->
                        if (checked) {
                            selectedDays.add(day)
                        } else {
                            selectedDays.remove(day)
                        }
                    }
                )

                Text(text = day)
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                validationMessage = ""

                if (pickupLocation.isBlank()) {
                    validationMessage = "Please enter a pickup location."
                } else if (
                    commuteType != "Morning" && dropoffLocation.isBlank()
                ) {
                    validationMessage = "Please enter a drop-off location."

                } else if (selectedDays.isEmpty()) {
                    validationMessage = "Please select at least one day."
                } else {
                    val rideRequest = RideRequest(
                        rideOfferId = selectedRideOffer?.id ?: "",
                        driverId = selectedRideOffer?.driverId ?: "",
                        commuteType = commuteType,
                        pickupLocation = pickupLocation.trim(),
                        dropoffLocation = dropoffLocation.trim(),
                        seatsRequired = seatsRequired,
                        requiredDays = selectedDays.toList()
                    )

                    requestViewModel.publishRideRequest(rideRequest)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading
        ) {
            Text("Publish Request")
        }
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        if (successMessage.isNotBlank()) {
            Text(
                text = successMessage,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        if (errorMessage.isNotBlank()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
        if (validationMessage.isNotBlank()) {
            Text(
                text = validationMessage,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        // ADD ALERT DIALOG HERE

        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = {
                    showSuccessDialog = false
                },
                title = {
                    Text("Request Sent!")
                },
                text = {
                    Text(
                        "Your carpool request has been sent successfully. " +
                                "You can check its status under My Carpool."
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            showSuccessDialog = false
                            onRequestPublished()
                        }
                    ) {
                        Text("OK")
                    }
                }
            )
        }
    } // Column ends here
    }
