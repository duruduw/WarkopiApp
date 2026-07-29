package com.alif.warkopiapp.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL =
        "https://script.google.com/macros/s/AKfycbyQ0rpw8rNc_k31EPnlTGTfZVzYawxCGlFJHcb86XR4GZw96txiJtoIHV6rr-l0KU6A5Q/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}