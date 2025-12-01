package com.example.linguaconnect.data.api

import com.example.linguaconnect.data.model.ApiUser
import retrofit2.http.GET
import retrofit2.http.Query


data class RandomUserResponse(val results: List<ApiUser>)

interface ApiService {
    @GET("api/")
    suspend fun getRandomUsers(@Query("results") results: Int = 20): RandomUserResponse
}