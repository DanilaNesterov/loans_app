package com.example.nesterovhomework.core_loans.di

import android.content.Context
import androidx.room.Room
import com.example.nesterovhomework.core_loans.data.local.LoanDao
import com.example.nesterovhomework.core_loans.data.local.LoanDatabase
import com.example.nesterovhomework.core_loans.data.local.LoanLocalDataSource
import com.example.nesterovhomework.core_loans.data.local.LoanLocalDataSourceImpl
import com.example.nesterovhomework.core_loans.data.remote.LoanApiService
import com.example.nesterovhomework.core_loans.data.remote.LoanRemoteDataSource
import com.example.nesterovhomework.core_loans.data.remote.LoanRemoteDataSourceImpl
import com.example.nesterovhomework.core_loans.data.repository.LoanRepositoryImpl
import com.example.nesterovhomework.core_loans.domain.repository.LoanRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
abstract class LoanModule {

    @Binds
    @Singleton
    abstract fun bindsLoanRepository(
        loanRepositoryImpl: LoanRepositoryImpl
    ): LoanRepository

    @Binds
    @Singleton
    abstract fun bindLoanRemoteDataSource(
        loanRemoteDataSourceImpl: LoanRemoteDataSourceImpl
    ): LoanRemoteDataSource

    @Binds
    @Singleton
    abstract fun bindLoanLocalDataSource(
        loanLocalDataSourceImpl: LoanLocalDataSourceImpl
    ): LoanLocalDataSource

    companion object {

        @Provides
        @Singleton
        fun provideLoanDatabase(context: Context): LoanDatabase =
            Room.databaseBuilder(
                context,
                LoanDatabase::class.java,
                LoanDatabase.LOAN_DATABASE_NAME
            ).build()

        @Provides
        fun provideLoanDao(loanDatabase: LoanDatabase): LoanDao =
            loanDatabase.loansDao()

        @Provides
        @Singleton
        fun provideLoanApiService(retrofit: Retrofit): LoanApiService =
            retrofit.create(LoanApiService::class.java)
    }
}