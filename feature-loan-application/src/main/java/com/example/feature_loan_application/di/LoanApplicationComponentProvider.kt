package com.example.feature_loan_application.di

import com.example.core_loans.domain.model.LoanRequest

interface LoanApplicationComponentProvider {
    fun provideLoanApplicationComponent(loanRequest: LoanRequest?): LoanApplicationComponent
}