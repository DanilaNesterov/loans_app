package com.example.nesterovhomework.feature_loan_application.di

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest

interface LoanApplicationComponentProvider {
    fun provideLoanApplicationComponent(loanRequest: LoanRequest?): LoanApplicationComponent
}