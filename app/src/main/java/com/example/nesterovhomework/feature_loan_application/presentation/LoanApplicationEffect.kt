package com.example.nesterovhomework.feature_loan_application.presentation

import com.example.nesterovhomework.core_ui.model.ErrorMessage

interface LoanApplicationEffect {

    data object NavigateToLoanRegisteredScreen: LoanApplicationEffect

    data class ShowMessage(val message: ErrorMessage) : LoanApplicationEffect
}