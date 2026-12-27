
package com.example.schoolpool.data.repository

import com.example.schoolpool.data.remote.api.RetrofitInstance
import com.example.schoolpool.data.remote.model.PhotonResponse

class LocationRepository {

    suspend fun searchLocations(query: String): PhotonResponse {
        return RetrofitInstance.apiService.searchLocations(query)
    }
}
