package com.example.feature_home.loan_amount.presentation

sealed interface LoanAmountEvent {

    data class AmountChanged(val amount: Float) : LoanAmountEvent

    data object ContinueClicked : LoanAmountEvent

    data object EditClicked : LoanAmountEvent

    data class EditAmountChanged(val value: String) : LoanAmountEvent

    data object EditDone : LoanAmountEvent

    data object ScreenFocused : LoanAmountEvent

    data object RetryClicked : LoanAmountEvent
}