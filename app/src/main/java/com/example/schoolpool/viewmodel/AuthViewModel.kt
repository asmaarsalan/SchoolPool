package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.repository.AuthRepository

class AuthViewModel : ViewModel() {

    private val repository = AuthRepository()
    fun signIn(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.signIn(
            email = email,
            password = password,
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }
}