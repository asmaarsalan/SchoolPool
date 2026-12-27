package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.repository.FirestoreRepository

class FirestoreViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    fun addParent(
        parentName: String,
        email: String,
        isOfferingRide: Boolean,
        isLookingForRide: Boolean,
        onSuccess: () -> Unit
    ) {
        repository.addParent(
            parentName = parentName,
            email = email,
            isOfferingRide = isOfferingRide,
            isLookingForRide = isLookingForRide,
            onSuccess = onSuccess
        )
    }

    fun getParents(
        onSuccess: () -> Unit
    ) {
        repository.getParents(
            onSuccess = onSuccess
        )
    }
}