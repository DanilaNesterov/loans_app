package com.example.nesterovhomework.core_auth.di

import dagger.Module


@Module(
    includes = [
        AuthBindsModule::class,
        AuthProvidesModule::class
    ]
)
interface AuthModule