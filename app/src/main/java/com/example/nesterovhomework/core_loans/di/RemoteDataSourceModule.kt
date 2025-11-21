package com.example.nesterovhomework.core_loans.di

import com.example.nesterovhomework.core_auth.datasource.AuthRemoteDataSource
import com.example.nesterovhomework.core_auth.datasource.AuthRemoteDataSourceImpl
import com.example.nesterovhomework.core_loans.datasource.LoanRemoteDataSource
import com.example.nesterovhomework.core_loans.datasource.LoanRemoteDataSourceImpl
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface RemoteDataSourceModule {

    @Binds
    @Singleton
    fun bindAuthRemoteDataSource(
        authRemoteDataSourceImpl: AuthRemoteDataSourceImpl
    ): AuthRemoteDataSource

    @Binds
    @Singleton
    fun bindLoanRemoteDataSource(
        loanRemoteDataSourceImpl: LoanRemoteDataSourceImpl
    ): LoanRemoteDataSource
}