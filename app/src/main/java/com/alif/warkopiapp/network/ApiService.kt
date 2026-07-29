package com.alif.warkopiapp.network

import com.alif.warkopiapp.model.WarkopiModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("exec")
    suspend fun getWarkopiData(): Response<List<WarkopiModel>>

}