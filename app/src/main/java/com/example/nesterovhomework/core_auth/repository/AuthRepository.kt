package com.example.nesterovhomework.core_auth.repository

import com.example.nesterovhomework.core_auth.entity.Auth

interface AuthRepository {

    suspend fun isAuthenticated(): Boolean

    suspend fun login(auth: Auth)

    suspend fun register(auth: Auth)

    suspend fun logout()
}