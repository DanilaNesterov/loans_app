package com.example.nesterovhomework.core_auth.datasource

import com.example.nesterovhomework.core_auth.entity.Auth
import com.example.nesterovhomework.core_network.api.AuthApiService
import com.example.nesterovhomework.core_auth.mapper.AuthDtoMapper
import javax.inject.Inject

interface AuthRemoteDataSource {

    suspend fun register(auth: Auth): String

    suspend fun login(auth: Auth): String
}

class AuthRemoteDataSourceImpl @Inject constructor(
    private val authApiService: AuthApiService,
    private val authDtoMapper: AuthDtoMapper
): AuthRemoteDataSource {

    override suspend fun register(auth: Auth): String {
        val authDto = authDtoMapper.toDto(auth)
        authApiService.register(authDto)
        return authApiService.login(authDto)
    }

    override suspend fun login(auth: Auth): String {
        val authDto = authDtoMapper.toDto(auth)
        return authApiService.login(authDto)
    }
}