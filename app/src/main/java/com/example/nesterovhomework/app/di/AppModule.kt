package com.example.nesterovhomework.app.di

import com.example.nesterovhomework.core_auth.di.AuthModule
import com.example.nesterovhomework.core_loans.di.LoanModule
import com.example.nesterovhomework.core_network.di.NetworkModule
import dagger.Module

@Module(
    includes = [
        NetworkModule::class,
        LoanModule::class,
        AuthModule::class,
        NavigationModule::class
    ]
)
interface AppModule