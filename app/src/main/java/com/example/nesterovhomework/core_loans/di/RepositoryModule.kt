package com.example.nesterovhomework.core_loans.di

import com.example.nesterovhomework.core_auth.repository.AuthRepository
import com.example.nesterovhomework.core_auth.repository.AuthRepositoryImpl
import com.example.nesterovhomework.core_loans.repository.LoanRepository
import com.example.nesterovhomework.core_loans.repository.LoanRepositoryImpl
import dagger.Binds
import dagger.Module
import javax.inject.Singleton

@Module
interface RepositoryModule {

    @Binds
    @Singleton
    fun bindsAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    fun bindsLoanRepository(
        loanRepositoryImpl: LoanRepositoryImpl
    ): LoanRepository
}