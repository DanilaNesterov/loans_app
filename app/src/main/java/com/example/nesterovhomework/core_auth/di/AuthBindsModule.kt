package com.example.nesterovhomework.core_auth.di

import com.example.nesterovhomework.core_auth.data.remote.datasource.AuthRemoteDataSource
import com.example.nesterovhomework.core_auth.data.remote.datasource.AuthRemoteDataSourceImpl
import com.example.nesterovhomework.core_auth.data.repository.AuthRepositoryImpl
import com.example.nesterovhomework.core_auth.domain.AuthRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface AuthBindsModule {

    @Binds
    @Singleton
    fun bindsAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    fun bindAuthRemoteDataSource(
        authRemoteDataSourceImpl: AuthRemoteDataSourceImpl
    ): AuthRemoteDataSource
}