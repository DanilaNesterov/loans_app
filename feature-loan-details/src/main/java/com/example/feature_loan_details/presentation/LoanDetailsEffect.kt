package com.example.feature_loan_details.presentation

import com.example.core_ui.model.ErrorMessage

sealed interface LoanDetailsEffect {

    data class ShowMessage(val message: ErrorMessage) : LoanDetailsEffect
}