package com.example.schoolpool.data.firebase

data class Parent(
    val parentName: String = "",
    val email: String = "",
    val isOfferingRide: Boolean = false,
    val isLookingForRide: Boolean = false
)