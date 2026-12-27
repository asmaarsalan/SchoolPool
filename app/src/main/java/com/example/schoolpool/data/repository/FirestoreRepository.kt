package com.example.schoolpool.data.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.example.schoolpool.data.firebase.Parent
import com.google.firebase.auth.FirebaseAuth

class FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()
    fun addParent(
        parentName: String,
        email: String,
        isOfferingRide: Boolean,
        isLookingForRide: Boolean,
        onSuccess: () -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            Log.e("SchoolPoolFirestore", "No authenticated user found.")
            return
        }
        val parent = Parent(
            parentName = parentName,
            email = email,
            isOfferingRide = isOfferingRide,
            isLookingForRide = isLookingForRide
        )

        db.collection("users")
            .document(uid)
            .set(parent)
            .addOnSuccessListener {
                Log.d("SchoolPoolFirestore", "Parent added with UID: $uid")
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e("SchoolPoolFirestore", "Error adding parent", exception)
            }

    }
    fun getParents(
        onSuccess: () -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            Log.e("SchoolPoolFirestore", "No authenticated user found.")
            return
        }

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()){

                    Log.d(
                        "SchoolPoolFirestore",
                        "Parent ID: ${document.id}, Data: ${document.data}"
                    )
                } else {
                    Log.d("SchoolPoolFirestore", "No parent profile found for UID: $uid")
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