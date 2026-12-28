package com.example.schoolpool.data.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.example.schoolpool.data.firebase.Parent
import com.google.firebase.auth.FirebaseAuth

class FirestoreRepository {
    private val db = FirebaseFirestore.getInstance()
    fun addParent(
        parent: Parent,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }
            db.collection("users")
            .document(uid)
            .set(parent)
            .addOnSuccessListener {
                Log.d("SchoolPoolFirestore", "Parent profile saved: $uid")
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e("SchoolPoolFirestore", "Error saving parent profile", exception)
                onFailure(exception)
            }

    }
    fun getParents(
        onSuccess: (Parent) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }
        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    val parent = document.toObject(Parent::class.java)
                    if (parent != null) {
                        Log.d(
                            "SchoolPoolFirestore",
                            "Parent profile retrieved: $uid"
                        )
                        onSuccess(parent)
                    } else {
                        onFailure(Exception("Unable to read parent profile."))
                    }
                } else {
                    onFailure(Exception("Parent profile not found."))
                }
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error getting parent profile",
                    exception
                )
                onFailure(exception)
            }
    }

}