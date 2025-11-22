package com.example.nesterovhomework.feature_loan_details.di

interface LoanDetailsComponentProvider {
    fun provideLoanDetailsComponent(id: Long?): LoanDetailsComponent
}