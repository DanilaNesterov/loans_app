package com.example.feature_loan_application.usecase

import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import com.example.feature_loan_application.R
import javax.inject.Inject

class ValidatePhoneNumberUseCase @Inject constructor() {
    operator fun invoke(phoneNumber: String): ValidationResult {
        if (phoneNumber.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_blank)
            )
        }

        val digits = phoneNumber.filter { it.isDigit() }
        if (digits.length != 11) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_phone_number_error_invalid)
            )
        }

        return ValidationResult(successful = true)
    }
}