package com.example.finalproject_fall26.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


object RetrofitInstance {
    private const val BASE_URL = "https://photon.komoot.io/" // TODO: Replace with your approved API base URL

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val apiService: PhotonApiService by lazy {
        retrofit.create(PhotonApiService::class.java)
    }
}
