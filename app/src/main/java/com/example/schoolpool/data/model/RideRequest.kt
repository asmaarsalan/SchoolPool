package com.example.schoolpool.data.model

data class RideRequest(
    val id: String = "",
    val requesterId: String = "",
    val rideOfferId: String = "",
    val driverId: String = "",
    val commuteType: String = "",
    val pickupLocation: String = "",
    val dropoffLocation: String = "",
    val seatsRequired: Int = 1,
    val requiredDays: List<String> = emptyList(),
    val status: String = "Pending",
    val acceptedBy: String = "",
    val createdAt: Long = System.currentTimeMillis()
)