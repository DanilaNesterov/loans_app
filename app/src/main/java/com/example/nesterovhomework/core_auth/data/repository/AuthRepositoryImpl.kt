package com.example.nesterovhomework.core_auth.data.repository

import com.example.nesterovhomework.core_auth.data.local.TokenDataSource
import com.example.nesterovhomework.core_auth.data.remote.datasource.AuthRemoteDataSource
import com.example.nesterovhomework.core_auth.domain.Auth
import com.example.nesterovhomework.core_auth.domain.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authRemoteDataSource: AuthRemoteDataSource,
    private val tokenDataSource: TokenDataSource
) : AuthRepository {

    override suspend fun isAuthenticated(): Boolean =
        tokenDataSource.getToken() != null

    override suspend fun login(auth: Auth) {
        tokenDataSource.clearToken()
        val token = authRemoteDataSource.login(auth)
        tokenDataSource.saveToken(token)
    }

    override suspend fun register(auth: Auth) {
        tokenDataSource.clearToken()
        val token = authRemoteDataSource.register(auth)
        tokenDataSource.saveToken(token)
    }

    override suspend fun logout() {
        tokenDataSource.clearToken()
    }
}