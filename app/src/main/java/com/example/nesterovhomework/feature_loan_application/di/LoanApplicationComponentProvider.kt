package com.example.nesterovhomework.feature_loan_application.di

import com.example.nesterovhomework.core_loans.entity.LoanRequest

interface LoanApplicationComponentProvider {
    fun provideLoanApplicationComponent(loanRequest: LoanRequest): LoanApplicationComponent
}