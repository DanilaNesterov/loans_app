package com.example.nesterovhomework.core_auth.repository

import com.example.nesterovhomework.core_auth.datasource.AuthRemoteDataSource
import com.example.nesterovhomework.core_auth.datasource.TokenDataSource
import com.example.nesterovhomework.core_auth.entity.Auth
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