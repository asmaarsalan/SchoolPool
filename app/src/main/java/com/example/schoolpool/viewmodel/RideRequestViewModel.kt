package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.model.RideRequest
import com.example.schoolpool.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RideRequestViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _successMessage = MutableStateFlow("")
    val successMessage: StateFlow<String> = _successMessage

    private val _errorMessage = MutableStateFlow("")
    val errorMessage: StateFlow<String> = _errorMessage

    fun publishRideRequest(rideRequest: RideRequest) {
        _isLoading.value = true
        _successMessage.value = ""
        _errorMessage.value = ""

        repository.addRideRequest(
            rideRequest = rideRequest,
            onSuccess = {
                _isLoading.value = false
                _successMessage.value = "Ride request published successfully!"
            },
            onFailure = { exception ->
                _isLoading.value = false
                _errorMessage.value =
                    exception.message ?: "Unable to publish ride request."
            }
        )
    }
}