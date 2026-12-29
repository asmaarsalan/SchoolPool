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

    fun register(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.register(
            email = email,
            password = password,
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }
    fun sendVerificationEmail(
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.sendVerificationEmail(
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }
    fun isEmailVerified(): Boolean {
        return repository.isEmailVerified()
    }
    fun reloadUser(
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.reloadUser(
            onSuccess = onSuccess,
            onFailure = onFailure
        )
    }fun signOut() {
        repository.signOut()
    }

}