package com.example.nesterovhomework.feature_loan_details.presentation

import com.example.nesterovhomework.core_ui.model.LoanUiModel

sealed interface LoanDetailsState {

    data object Initial : LoanDetailsState

    data object Loading : LoanDetailsState

    data class Content(val loan: LoanUiModel) : LoanDetailsState
}