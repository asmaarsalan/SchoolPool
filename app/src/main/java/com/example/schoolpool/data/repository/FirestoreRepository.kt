package com.example.schoolpool.data.repository

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import com.example.schoolpool.data.firebase.Parent
import com.google.firebase.auth.FirebaseAuth
import com.example.schoolpool.data.model.RideOffer
import com.example.schoolpool.data.model.RideRequest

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
    fun addRideOffer(
        rideOffer: RideOffer,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        val rideOfferWithDriver = rideOffer.copy(driverId = uid)

        db.collection("rideOffers")
            .add(rideOfferWithDriver)
            .addOnSuccessListener { document ->
                Log.d(
                    "SchoolPoolFirestore",
                    "Ride offer saved: ${document.id}"
                )
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error saving ride offer",
                    exception
                )
                onFailure(exception)
            }
    }
    fun getRideOffers(
        onSuccess: (List<RideOffer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        db.collection("rideOffers")
            .get()
            .addOnSuccessListener { result ->

                val rideOffers = result.documents.mapNotNull { document ->
                    document.toObject(RideOffer::class.java)?.copy(
                        id = document.id
                    )
                }

                Log.d(
                    "SchoolPoolFirestore",
                    "Retrieved ${rideOffers.size} ride offers"
                )

                onSuccess(rideOffers)
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error retrieving ride offers",
                    exception
                )
                onFailure(exception)
            }
    }

    fun getMyRideOffers(
        onSuccess: (List<RideOffer>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        db.collection("rideOffers")
            .whereEqualTo("driverId", uid)
            .get()
            .addOnSuccessListener { result ->

                val rideOffers = result.documents.mapNotNull { document ->
                    document.toObject(RideOffer::class.java)?.copy(
                        id = document.id
                    )
                }

                onSuccess(rideOffers)
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error retrieving my ride offers",
                    exception
                )
                onFailure(exception)
            }
    }
    fun addRideRequest(
        rideRequest: RideRequest,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        val requestWithParent = rideRequest.copy(requesterId = uid)

        db.collection("rideRequests")
            .add(requestWithParent)
            .addOnSuccessListener { document ->
                Log.d(
                    "SchoolPoolFirestore",
                    "Ride request saved: ${document.id}"
                )
                onSuccess()
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error saving ride request",
                    exception
                )
                onFailure(exception)
            }
    }
    fun getRideRequests(
        onSuccess: (List<RideRequest>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        db.collection("rideRequests")
            .whereEqualTo("status", "Pending")
            .whereEqualTo("driverId", uid)
            .get()
            .addOnSuccessListener { result ->

                val requests = result.documents.mapNotNull { document ->
                    document.toObject(RideRequest::class.java)?.copy(
                        id = document.id
                    )
                }

                Log.d(
                    "SchoolPoolFirestore",
                    "Retrieved ${requests.size} pending ride requests"
                )

                onSuccess(requests)
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error retrieving ride requests",
                    exception
                )
                onFailure(exception)
            }
    }
    fun getMyRideRequests(
        onSuccess: (List<RideRequest>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        db.collection("rideRequests")
            .whereEqualTo("requesterId", uid)
            .get()
            .addOnSuccessListener { result ->

                val requests = result.documents.mapNotNull { document ->
                    document.toObject(RideRequest::class.java)
                }

                onSuccess(requests)
            }
            .addOnFailureListener { exception ->
                Log.e(
                    "SchoolPoolFirestore",
                    "Error retrieving my ride requests",
                    exception
                )
                onFailure(exception)
            }

    }

    fun acceptRideRequest(
        requestId: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        val requestRef = db.collection("rideRequests")
            .document(requestId)

        db.runTransaction { transaction ->

            val document = transaction.get(requestRef)

            if (!document.exists()) {
                throw Exception("Ride request not found.")
            }

            val currentStatus = document.getString("status")

            if (currentStatus != "Pending") {
                throw Exception("This ride request has already been accepted.")
            }

            transaction.update(
                requestRef,
                "status", "Accepted",
                "acceptedBy", uid
            )

            true

        }.addOnSuccessListener {
            Log.d(
                "SchoolPoolFirestore",
                "Ride request accepted: $requestId"
            )
            onSuccess()
        }.addOnFailureListener { exception ->
            Log.e(
                "SchoolPoolFirestore",
                "Error accepting ride request",
                exception
            )
            onFailure(exception)
        }
    }

    fun getAcceptedRideRequests(
        onSuccess: (List<RideRequest>) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = FirebaseAuth.getInstance().currentUser?.uid

        if (uid == null) {
            onFailure(Exception("No authenticated user found."))
            return
        }

        db.collection("rideOffers")
            .whereEqualTo("driverId", uid)
            .get()
            .addOnSuccessListener { offerResult ->

                val offerIds = offerResult.documents.map { it.id }

                if (offerIds.isEmpty()) {
                    onSuccess(emptyList())
                    return@addOnSuccessListener
                }

                db.collection("rideRequests")
                    .whereEqualTo("acceptedBy", uid)
                    .whereEqualTo("status", "Accepted")
                    .get()
                    .addOnSuccessListener { requestResult ->

                        val requests = requestResult.documents.mapNotNull { document ->
                            document.toObject(RideRequest::class.java)
                                ?.takeIf { it.driverId == uid && it.rideOfferId in offerIds }
                                ?.copy(id = document.id)
                        }

                        onSuccess(requests)
                    }
                    .addOnFailureListener { exception ->
                        onFailure(exception)
                    }
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }
}