package com.example.feature_loan_application.presentation

import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.model.UiText

sealed interface LoanApplicationState {

    data object Initial: LoanApplicationState

    data object Loading: LoanApplicationState

    data class Content(
        val loanRequest: LoanRequest,
        val firstNameError: UiText? = null,
        val lastNameError: UiText? = null,
        val phoneNumberError: UiText? = null
    ) : LoanApplicationState
}