package com.example.nesterovhomework.feature_home.recent_loans.presentation

import com.example.nesterovhomework.core_ui.model.ErrorMessage

sealed interface RecentLoansEffect {

    data object NavigateToLoanHistory: RecentLoansEffect

    data class NavigateToLoanDetails(val id: Long): RecentLoansEffect

    data class ShowMessage(val message: ErrorMessage) : RecentLoansEffect
}