package com.example.nesterovhomework.di

import com.example.core_auth.di.AuthModule
import com.example.core_loans.di.LoanModule
import com.example.core_network.di.NetworkModule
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