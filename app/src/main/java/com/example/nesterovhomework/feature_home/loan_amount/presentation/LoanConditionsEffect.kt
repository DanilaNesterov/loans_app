package com.example.nesterovhomework.feature_home.loan_amount.presentation

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_ui.model.ErrorMessage

sealed interface LoanConditionsEffect {

    data class NavigateToCreateLoan(val loanRequest: LoanRequest) : LoanConditionsEffect

    data class ShowMessage(val message: ErrorMessage) : LoanConditionsEffect
}