
package com.example.schoolpool.data.firebase

data class Parent(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val studentName: String = "",
    val studentId: String = "",
    val schoolName: String = "",
    val relationship: String = "",
    val offeringRide: Boolean = false,
    val lookingForRide: Boolean = false,
    val verificationStatus: String = "Pending"
)
