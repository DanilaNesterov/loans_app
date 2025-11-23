package com.example.feature_loan_history.presentation

import com.example.core_loans.presentation.LoanUiModel

sealed interface LoanHistoryState {

    data object Initial: LoanHistoryState

    data object Loading: LoanHistoryState

    data class Refreshing(val loans: List<LoanUiModel>): LoanHistoryState

    data class Content(val loans: List<LoanUiModel>): LoanHistoryState
}