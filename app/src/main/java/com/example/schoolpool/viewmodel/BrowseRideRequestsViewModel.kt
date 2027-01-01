package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import com.example.schoolpool.data.model.RideRequest
import com.example.schoolpool.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BrowseRideRequestsViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    private val _rideRequests =
        MutableStateFlow<List<RideRequest>>(emptyList())
    val rideRequests: StateFlow<List<RideRequest>> = _rideRequests

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow("")
    val errorMessage: StateFlow<String> = _errorMessage

    private val _successMessage = MutableStateFlow("")
    val successMessage: StateFlow<String> = _successMessage

    private val _isAccepting = MutableStateFlow(false)
    val isAccepting: StateFlow<Boolean> = _isAccepting

    fun loadRideRequests() {
        _isLoading.value = true
        _errorMessage.value = ""

        repository.getRideRequests(
            onSuccess = { requests ->
                _rideRequests.value = requests
                _isLoading.value = false
            },
            onFailure = { exception ->
                _errorMessage.value =
                    exception.message ?: "Unable to load ride requests."
                _isLoading.value = false
            }
        )
    }

    fun acceptRequest(requestId: String) {
        _isAccepting.value = true
        _errorMessage.value = ""
        _successMessage.value = ""

        repository.acceptRideRequest(
            requestId = requestId,
            onSuccess = {
                _isAccepting.value = false
                _successMessage.value = "Ride request accepted successfully!"
                loadRideRequests()
            },
            onFailure = { exception ->
                _isAccepting.value = false
                _errorMessage.value =
                    exception.message ?: "Unable to accept ride request."
            }
        )
    }

}