package com.example.nesterovhomework.feature_loan_details.presentation

import com.example.nesterovhomework.core_ui.model.ErrorMessage

sealed interface LoanDetailsEffect {

    data class ShowMessage(val message: ErrorMessage) : LoanDetailsEffect
}