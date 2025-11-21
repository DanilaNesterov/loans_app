package com.example.nesterovhomework.feature_home.loan_amount.presentation

sealed interface LoanConditionsEvent {

    data class AmountChanged(val amount: Float) : LoanConditionsEvent

    data object ContinueClicked : LoanConditionsEvent

    data object EditClicked : LoanConditionsEvent

    data class EditAmountChanged(val value: String) : LoanConditionsEvent

    data object EditDone : LoanConditionsEvent

    data object ScreenFocused : LoanConditionsEvent
}