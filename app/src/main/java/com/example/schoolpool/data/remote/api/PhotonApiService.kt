package com.example.schoolpool.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Query
import com.example.schoolpool.data.remote.model.PhotonResponse
import retrofit2.http.Headers
interface PhotonApiService {

    @Headers("User-Agent: SchoolPool/1.0 (https://github.com/asmaarsalan)")
       @GET("api/")
    suspend fun searchLocations(
        @Query("q") query: String,
        @Query("limit") limit: Int = 5,
        @Query("lat") latitude: Double = 43.5183,
        @Query("lon") longitude: Double = -79.8774
    ): PhotonResponse
}