package com.example.schoolpool.data.model

data class RideOffer(

    val driverId: String = "",

    val morningAvailable: Boolean = false,
    val morningLocation: String = "",
    val morningLocationType: String = "",

    val afternoonAvailable: Boolean = false,
    val afternoonLocation: String = "",
    val afternoonLocationType: String = "",

    val availableSeats: Int = 3,

    val availableDays: List<String> = emptyList(),

    val schoolName: String = "",

    val verificationStatus: String = "Pending",

    val createdAt: Long = System.currentTimeMillis()
)
