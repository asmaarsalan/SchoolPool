package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.model.RideOffer
import com.example.schoolpool.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RideOfferViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _successMessage = MutableStateFlow<String?>(null)
    val successMessage: StateFlow<String?> = _successMessage

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun publishRide(rideOffer: RideOffer) {

        _isLoading.value = true
        _successMessage.value = null
        _errorMessage.value = null

        repository.addRideOffer(
            rideOffer = rideOffer,

            onSuccess = {
                _isLoading.value = false
                _successMessage.value = "Ride offer published successfully!"
            },

            onFailure = { exception ->
                _isLoading.value = false
                _errorMessage.value =
                    exception.message ?: "Unable to publish ride offer."
            }
        )
    }
}
