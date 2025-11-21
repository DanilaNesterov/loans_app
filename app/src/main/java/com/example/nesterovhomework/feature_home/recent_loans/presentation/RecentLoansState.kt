package com.example.nesterovhomework.feature_home.recent_loans.presentation

import com.example.nesterovhomework.core_ui.model.LoanUiModel

sealed interface RecentLoansState {

    data object Initial : RecentLoansState

    data object Loading : RecentLoansState

    data class Content(val loans: List<LoanUiModel>) : RecentLoansState
}