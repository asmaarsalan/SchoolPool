
package com.example.schoolpool.data.firebase

data class Parent(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val studentName: String = "",
    val studentId: String = "",
    val schoolName: String = "",
    val relationship: String = "",
    val isOfferingRide: Boolean = false,
    val isLookingForRide: Boolean = false,
    val verificationStatus: String = "Pending"
)
