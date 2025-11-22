package com.example.nesterovhomework.feature_loan_application.presentation

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest

sealed interface LoanApplicationState {

    data object Initial: LoanApplicationState

    data object Loading: LoanApplicationState

    data class Content(val loanRequest: LoanRequest) : LoanApplicationState
}