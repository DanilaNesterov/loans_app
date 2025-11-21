package com.example.nesterovhomework.feature_loan_history.presentation

import com.example.nesterovhomework.core_ui.model.ErrorMessage

sealed interface LoanHistoryEffect {

    data class NavigateToLoanDetails(val id: Long): LoanHistoryEffect

    data class ShowMessage(val message: ErrorMessage) : LoanHistoryEffect
}