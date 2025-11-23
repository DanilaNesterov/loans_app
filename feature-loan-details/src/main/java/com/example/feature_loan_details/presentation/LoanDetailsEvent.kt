package com.example.feature_loan_details.presentation

sealed interface LoanDetailsEvent {

    data object ScreenFocused: LoanDetailsEvent
}