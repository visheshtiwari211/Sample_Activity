package com.example.sample_activity.network

import com.example.sample_activity.dataclasses.RandomUserResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("api/")
    suspend fun getUsers(
        @Query("results") results: Int
    ): RandomUserResponse
}