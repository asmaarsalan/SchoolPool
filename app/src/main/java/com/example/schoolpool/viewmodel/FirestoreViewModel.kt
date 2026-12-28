package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.firebase.Parent
import com.example.schoolpool.data.repository.FirestoreRepository

class FirestoreViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    fun addParent(
        parent: Parent,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.addParent(
            parent = parent,
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }

    fun getParents(
        onSuccess: (Parent) -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.getParents(
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }
}