package com.example.nesterovhomework.core_auth.domain

interface AuthRepository {

    suspend fun isAuthenticated(): Boolean

    suspend fun login(auth: Auth)

    suspend fun register(auth: Auth)

    suspend fun logout()
}