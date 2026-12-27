package com.example.schoolpool.data.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore


class FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()
    fun addParent(
        parentName: String,
        email: String,
        isOfferingRide: Boolean,
        isLookingForRide: Boolean,
        onSuccess: () -> Unit
    ) {
        val parent = hashMapOf(
            "parentName" to parentName,
            "email" to email,
            "isOfferingRide" to isOfferingRide,
            "isLookingForRide" to isLookingForRide
        )

        db.collection("users")
            .add(parent)
            .addOnSuccessListener { documentReference ->
                Log.d("SchoolPoolFirestore", "Parent added: ${documentReference.id}")
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e("SchoolPoolFirestore", "Error adding parent", exception)
            }

    }
    fun getParents(
        onSuccess: () -> Unit
    ) {
        db.collection("users")
            .get()
            .addOnSuccessListener { result ->
                for (document in result) {
                    Log.d(
                        "SchoolPoolFirestore",
                        "Parent ID: ${document.id}, Data: ${document.data}"
                    )
                }
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error getting parents",
                    exception
                )
            }
    }
}