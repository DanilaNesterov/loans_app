package com.example.nesterovhomework.core_network.api

import com.example.nesterovhomework.core_network.dto.AuthRequestDto
import com.example.nesterovhomework.core_network.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("login")
    suspend fun login(@Body authRequestDto: AuthRequestDto): String

    @POST("registration")
    suspend fun register(@Body authRequestDto: AuthRequestDto): UserDto
}