package com.example.feature_home.recent_loans.presentation

import com.example.core_loans.presentation.LoanUiModel

sealed interface RecentLoansState {

    data object Initial : RecentLoansState

    data object Loading : RecentLoansState

    data class Content(val loans: List<LoanUiModel>) : RecentLoansState
}