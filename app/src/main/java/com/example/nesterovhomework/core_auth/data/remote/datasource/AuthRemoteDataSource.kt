package com.example.nesterovhomework.core_auth.data.remote.datasource

import com.example.nesterovhomework.core_auth.data.mapper.AuthDtoMapper
import com.example.nesterovhomework.core_auth.data.remote.api.AuthApiService
import com.example.nesterovhomework.core_auth.domain.Auth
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