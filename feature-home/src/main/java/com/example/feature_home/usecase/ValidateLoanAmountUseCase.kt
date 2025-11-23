package com.example.feature_home.usecase

import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import com.example.feature_home.R
import javax.inject.Inject

class ValidateLoanAmountUseCase @Inject constructor() {
    operator fun invoke(amount: Long, maxAmount: Long): ValidationResult {
        if (amount < MIN_AMOUNT) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(
                    R.string.loan_amount_error_min,
                    MIN_AMOUNT
                )
            )
        }

        if (amount > maxAmount) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(
                    R.string.loan_amount_error_max,
                    maxAmount
                )
            )
        }

        return ValidationResult(successful = true)
    }

    companion object {
        private const val MIN_AMOUNT = 1000L
    }
}