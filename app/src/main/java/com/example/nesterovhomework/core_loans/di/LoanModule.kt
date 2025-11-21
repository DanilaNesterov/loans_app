package com.example.nesterovhomework.core_loans.di

import dagger.Module

@Module(
    includes = [
        LoanBindsModule::class,
        LoanProvidesModule::class
    ]
)
interface LoanModule