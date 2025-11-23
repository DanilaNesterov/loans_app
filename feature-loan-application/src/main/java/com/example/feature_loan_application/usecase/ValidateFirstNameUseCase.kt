package com.example.feature_loan_application.usecase

import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import com.example.feature_loan_application.R
import javax.inject.Inject

class ValidateFirstNameUseCase @Inject constructor() {

    private val firstNameRegex = "^[А-Яа-яЁё]+$".toRegex()

    operator fun invoke(firstName: String): ValidationResult {
        if (firstName.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_blank)
            )
        }

        if (!firstNameRegex.matches(firstName)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_only_letters)
            )
        }

        return ValidationResult(successful = true)
    }
}