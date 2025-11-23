package com.example.feature_loan_details.presentation

import com.example.core_loans.presentation.LoanUiModel

sealed interface LoanDetailsState {

    data object Initial : LoanDetailsState

    data object Loading : LoanDetailsState

    data class Content(val loan: LoanUiModel) : LoanDetailsState
}