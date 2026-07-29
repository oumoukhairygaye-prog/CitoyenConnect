package com.tonnom.citoyenconnect.data.remote

import com.tonnom.citoyenconnect.data.remote.api.IncidentApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://ton-api.com/api/"

    val apiService: IncidentApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IncidentApiService::class.java)
    }
}
