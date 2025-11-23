package com.example.feature_home.loan_amount.presentation

import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.model.ErrorMessage

sealed interface LoanAmountEffect {

    data class NavigateToCreateLoan(val loanRequest: LoanRequest) : LoanAmountEffect

    data class ShowMessage(val message: ErrorMessage) : LoanAmountEffect
}