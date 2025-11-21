package com.example.nesterovhomework.core_loans.di

import com.example.nesterovhomework.core_loans.data.remote.datasource.LoanRemoteDataSource
import com.example.nesterovhomework.core_loans.data.remote.datasource.LoanRemoteDataSourceImpl
import com.example.nesterovhomework.core_loans.data.repository.LoanRepositoryImpl
import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface LoanBindsModule {

    @Binds
    @Singleton
    fun bindsLoanRepository(
        loanRepositoryImpl: LoanRepositoryImpl
    ): LoanRepository

    @Binds
    @Singleton
    fun bindLoanRemoteDataSource(
        loanRemoteDataSourceImpl: LoanRemoteDataSourceImpl
    ): LoanRemoteDataSource
}