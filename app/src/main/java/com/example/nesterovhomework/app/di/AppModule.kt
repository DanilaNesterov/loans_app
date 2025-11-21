package com.example.nesterovhomework.app.di

import com.example.nesterovhomework.core_loans.di.RemoteDataSourceModule
import com.example.nesterovhomework.core_loans.di.RepositoryModule
import com.example.nesterovhomework.core_network.di.NetworkModule
import com.example.nesterovhomework.core_prefs.PreferencesDataSourceModule
import dagger.Module

@Module(
    includes = [
        NetworkModule::class,
        PreferencesDataSourceModule::class,
        RemoteDataSourceModule::class,
        RepositoryModule::class
    ]
)
interface AppModule