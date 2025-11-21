package com.example.nesterovhomework.feature_home.loan_amount.presentation

import com.example.nesterovhomework.core_loans.domain.model.LoanConditions

sealed interface LoanAmountState {

    data object Initial : LoanAmountState

    data object Loading : LoanAmountState

    data class Content(
        val amount: Float,
        val loanConditions: LoanConditions,
        val isEditing: Boolean = false,
        val editAmount: String = ""
    ) : LoanAmountState
}