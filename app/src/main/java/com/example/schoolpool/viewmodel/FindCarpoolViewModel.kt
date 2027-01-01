package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.schoolpool.data.model.RideOffer
import com.example.schoolpool.data.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FindCarpoolViewModel : ViewModel() {

    private val repository = FirestoreRepository()

    private val _rideOffers = MutableStateFlow<List<RideOffer>>(emptyList())
    val rideOffers: StateFlow<List<RideOffer>> = _rideOffers

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun loadRideOffers() {
        _isLoading.value = true
        _errorMessage.value = null

        repository.getRideOffers(
            onSuccess = { offers ->
                _rideOffers.value = offers
                _isLoading.value = false
            },
            onFailure = { exception ->
                _errorMessage.value =
                    exception.message ?: "Unable to load available rides."
                _isLoading.value = false
            }
        )
    }
}