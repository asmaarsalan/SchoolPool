
package com.example.finalproject_fall26.data.repository

import com.example.finalproject_fall26.data.remote.api.RetrofitInstance
import com.example.finalproject_fall26.data.remote.model.PhotonResponse

class LocationRepository {

    suspend fun searchLocations(query: String): PhotonResponse {
        return RetrofitInstance.apiService.searchLocations(query)
    }
}
