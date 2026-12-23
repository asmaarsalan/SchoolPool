package com.example.finalproject_fall26.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Query
import com.example.finalproject_fall26.data.remote.model.PhotonResponse
import retrofit2.http.Headers
interface PhotonApiService {

    @Headers("User-Agent: SchoolPool/1.0 (https://github.com/asmaarsalan)")
       @GET("api/")
    suspend fun searchLocations(
        @Query("q") query: String,
        @Query("limit") limit: Int = 5
    ): PhotonResponse
}