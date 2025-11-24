package com.example.feature_home.loan_amount.presentation

import com.example.core_loans.domain.model.LoanConditions
import com.example.core_ui.model.UiText

sealed interface LoanAmountState {

    data object Initial : LoanAmountState

    data object Loading : LoanAmountState

    data class Content(
        val amountInput: String = "1000",
        val amount: Long = 1000L,
        val amountError: UiText? = null,
        val loanConditions: LoanConditions,
        val isEditing: Boolean = false,
    ) : LoanAmountState

    data object Error : LoanAmountState
}