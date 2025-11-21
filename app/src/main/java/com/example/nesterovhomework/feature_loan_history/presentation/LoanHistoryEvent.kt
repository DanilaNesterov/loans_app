package com.example.nesterovhomework.feature_loan_history.presentation

sealed interface LoanHistoryEvent {

    data object PullToRefresh : LoanHistoryEvent

    data object ScreenFocused : LoanHistoryEvent

    data class LoanClicked(val id: Long) : LoanHistoryEvent
}