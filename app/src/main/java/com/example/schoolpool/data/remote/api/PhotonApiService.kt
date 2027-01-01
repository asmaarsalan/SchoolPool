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
        @Query("limit") limit: Int = 10,
        @Query("bbox") boundingBox: String = "-79.98,43.45,-79.75,43.60"
    ): PhotonResponse
}