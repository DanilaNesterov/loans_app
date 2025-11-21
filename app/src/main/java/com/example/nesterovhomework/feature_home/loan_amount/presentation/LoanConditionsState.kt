package com.example.nesterovhomework.feature_home.loan_amount.presentation

import com.example.nesterovhomework.core_loans.domain.model.LoanConditions

sealed interface LoanConditionsState {

    data object Initial : LoanConditionsState

    data object Loading : LoanConditionsState

    data class Content(
        val amount: Float,
        val loanConditions: LoanConditions,
        val isEditing: Boolean = false,
        val editAmount: String = ""
    ) : LoanConditionsState
}