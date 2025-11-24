package com.example.feature_loan_history.presentation

import com.example.core_ui.model.ErrorMessage

sealed interface LoanHistoryEffect {

    data class NavigateToLoanDetails(val id: Long): LoanHistoryEffect

    data object ShowRefreshSuccessMessage : LoanHistoryEffect

    data class ShowErrorMessage(val message: ErrorMessage) : LoanHistoryEffect
}