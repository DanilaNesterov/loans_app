package com.example.nesterovhomework.feature_home.recent_loans.presentation

sealed interface RecentLoansEvent {

    data object ShowLoanHistoryClicked: RecentLoansEvent

    data class LoanClicked(val id: Long): RecentLoansEvent

    data object ScreenFocused : RecentLoansEvent
}