package com.example.nesterovhomework.feature_loan_history.presentation

import com.example.nesterovhomework.core_ui.model.LoanUiModel

sealed interface LoanHistoryState {

    data object Initial: LoanHistoryState

    data object Loading: LoanHistoryState

    data class Refreshing(val loans: List<LoanUiModel>): LoanHistoryState

    data class Content(val loans: List<LoanUiModel>): LoanHistoryState
}