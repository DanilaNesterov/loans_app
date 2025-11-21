package com.example.nesterovhomework.core_auth.data.remote.api

import com.example.nesterovhomework.core_auth.data.remote.dto.AuthRequestDto
import com.example.nesterovhomework.core_auth.data.remote.dto.UserDto
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApiService {

    @POST("login")
    suspend fun login(@Body authRequestDto: AuthRequestDto): String

    @POST("registration")
    suspend fun register(@Body authRequestDto: AuthRequestDto): UserDto
}