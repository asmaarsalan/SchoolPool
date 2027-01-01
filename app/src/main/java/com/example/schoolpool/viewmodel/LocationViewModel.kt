package com.example.schoolpool.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.schoolpool.data.remote.model.PhotonResponse
import com.example.schoolpool.data.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.CancellationException

class LocationViewModel : ViewModel() {

    private val repository = LocationRepository()
    private var searchJob: Job? = null
    private val _locations = MutableStateFlow<PhotonResponse?>(null)
    val locations: StateFlow<PhotonResponse?> = _locations

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage


    fun searchLocations(query: String) {

        searchJob?.cancel()

        searchJob = viewModelScope.launch {

            delay(700)

            Log.d("SchoolPoolAPI", "Searching for: $query")

            _isLoading.value = true
            _errorMessage.value = null
            _locations.value = null

            try {
                val response = repository.searchLocations(query)

                _locations.value = response

                if (response.features.isNullOrEmpty()) {
                    Log.d("SchoolPoolAPI", "No locations found for: $query")
                } else {
                    Log.d(
                        "SchoolPoolAPI",
                        "Found ${response.features.size} locations"
                    )
                }

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {

                _errorMessage.value =
                    "Location search is temporarily unavailable. Please enter your location manually."

                Log.e("SchoolPoolAPI", "API Error: ${e.message}", e)

            } finally {
                _isLoading.value = false
            }
        }
    }

}