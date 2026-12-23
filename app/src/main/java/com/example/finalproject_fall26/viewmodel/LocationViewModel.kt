package com.example.finalproject_fall26.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.finalproject_fall26.data.remote.model.PhotonResponse
import com.example.finalproject_fall26.data.repository.LocationRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log

class LocationViewModel : ViewModel() {

    private val repository = LocationRepository()

    private val _locations = MutableStateFlow<PhotonResponse?>(null)
    val locations: StateFlow<PhotonResponse?> = _locations

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    init {
        searchLocations("Elsie Mcgill Secondary School, Ontario")
    }
    fun searchLocations(query: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val response = repository.searchLocations(query)
                Log.d("SchoolPoolAPI", "Search query: $query")
                _locations.value = response
                if (response.features.isNullOrEmpty()) {
                    Log.d("SchoolPoolAPI", "No locations found for: $query")
                } else {
                    Log.d("SchoolPoolAPI", "Found ${response.features.size} locations")
                }
                Log.d("SchoolPoolAPI", "========== PHOTON API RESULTS ==========")

                response.features?.forEach { feature ->

                    val properties = feature.properties
                    val coordinates = feature.geometry?.coordinates

                    val longitude = coordinates?.getOrNull(0)
                    val latitude = coordinates?.getOrNull(1)

                    Log.d("SchoolPoolAPI", "Name: ${properties?.name}")
                    Log.d("SchoolPoolAPI", "Street: ${properties?.street}")
                    Log.d("SchoolPoolAPI", "House Number: ${properties?.housenumber}")
                    Log.d("SchoolPoolAPI", "City: ${properties?.city}")
                    Log.d("SchoolPoolAPI", "Province: ${properties?.state}")
                    Log.d("SchoolPoolAPI", "Country: ${properties?.country}")
                    Log.d("SchoolPoolAPI", "Longitude: $longitude")
                    Log.d("SchoolPoolAPI", "Latitude: $latitude")
                    Log.d("SchoolPoolAPI", "----------------------------------")
                }

            } catch (e: Exception) {
                _errorMessage.value =
                    e.message ?: "Something went wrong while searching locations."

                Log.e("SchoolPoolAPI", "API Error: ${e.message}", e)
            } finally {
                _isLoading.value = false
            }
        }
    }

}