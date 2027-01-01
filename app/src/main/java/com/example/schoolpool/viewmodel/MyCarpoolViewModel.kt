package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.model.RideOffer
import com.example.schoolpool.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.schoolpool.data.model.RideRequest

class MyCarpoolViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    private val _rideOffers = MutableStateFlow<List<RideOffer>>(emptyList())

    private val _rideRequests =
        MutableStateFlow<List<RideRequest>>(emptyList())

    private val _acceptedRideRequests =
        MutableStateFlow<List<RideRequest>>(emptyList())

    val acceptedRideRequests: StateFlow<List<RideRequest>> =
        _acceptedRideRequests

    val rideRequests: StateFlow<List<RideRequest>> = _rideRequests
    val rideOffers: StateFlow<List<RideOffer>> = _rideOffers

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun loadMyRideOffers() {
        _isLoading.value = true
        _errorMessage.value = null

        repository.getMyRideOffers(
            onSuccess = { offers ->
                _rideOffers.value = offers
                _isLoading.value = false
            },
            onFailure = { exception ->
                _errorMessage.value =
                    exception.message ?: "Unable to load your ride offers."
                _isLoading.value = false
            }
        )
    }
    fun loadMyRideRequests() {
        repository.getMyRideRequests(
            onSuccess = { requests ->
                _rideRequests.value = requests
            },
            onFailure = { exception ->
                _errorMessage.value =
                    exception.message ?: "Unable to load your ride requests."
            }
        )
    }
    fun loadAcceptedRideRequests() {
        repository.getAcceptedRideRequests(
            onSuccess = { requests ->
                _acceptedRideRequests.value = requests
            },
            onFailure = { exception ->
                _errorMessage.value =
                    exception.message ?: "Unable to load accepted ride requests."
            }
        )
    }
}