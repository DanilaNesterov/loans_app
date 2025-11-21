package com.example.nesterovhomework.core_loans.di

import android.content.Context
import androidx.room.Room
import com.example.nesterovhomework.core_loans.data.local.LoanDao
import com.example.nesterovhomework.core_loans.data.local.LoanDatabase
import com.example.nesterovhomework.core_loans.data.remote.api.LoanApiService
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
class LoanProvidesModule {

    @Provides
    @Singleton
    fun provideLoanDatabase(context: Context): LoanDatabase =
        Room.databaseBuilder(
            context,
            LoanDatabase::class.java,
            LoanDatabase.Companion.LOAN_DATABASE_NAME
        ).build()

    @Provides
    fun provideLoanDao(loanDatabase: LoanDatabase): LoanDao =
        loanDatabase.loansDao()

    @Provides
    @Singleton
    fun provideLoanApiService(retrofit: Retrofit): LoanApiService =
        retrofit.create(LoanApiService::class.java)
}