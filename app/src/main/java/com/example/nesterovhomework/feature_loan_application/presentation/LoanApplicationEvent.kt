package com.example.nesterovhomework.feature_loan_application.presentation

interface LoanApplicationEvent {

    data class FirstNameChanged(val firstName: String): LoanApplicationEvent

    data class LastNameChanged(val lastName: String): LoanApplicationEvent

    data class PhoneNumberChanged(val phoneNumber: String): LoanApplicationEvent

    data object ApplyLoanClicked : LoanApplicationEvent

    data object ScreenFocused : LoanApplicationEvent
}