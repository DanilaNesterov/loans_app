package com.example.feature_loan_application.usecase

import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import com.example.feature_loan_application.R
import javax.inject.Inject

class ValidateLastNameUseCase @Inject constructor() {

    private val lastNameRegex = "^[А-Яа-яЁё]+$".toRegex()

    operator fun invoke(lastName: String): ValidationResult {
        if (lastName.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_blank)
            )
        }

        if (!lastNameRegex.matches(lastName)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_only_letters)
            )
        }

        return ValidationResult(successful = true)
    }
}