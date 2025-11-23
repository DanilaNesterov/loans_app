package com.example.feature_auth.usecase

import com.example.feature_auth.R
import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import javax.inject.Inject

class ValidatePasswordUseCase @Inject constructor() {

    private val passwordRegex = Regex("^[a-zA-Z0-9]+$")

    operator fun invoke(password: String): ValidationResult {

        if (password.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.password_text_field_error_blank)
            )
        }

        if (password.length < MIN_PASSWORD_LENGTH) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(
                    R.string.password_text_field_error_length,
                    MIN_PASSWORD_LENGTH
                )
            )
        }

        if (!passwordRegex.matches(password)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_only_letters_and_digits)
            )
        }

        if (!hasLettersAndDigits(password)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(
                    R.string.password_text_field_error_contains_only_letters_and_digits
                )
            )
        }

        return ValidationResult(successful = true)
    }

    private fun hasLettersAndDigits(password: String): Boolean {
        return password.any { it.isLetter() } && password.any { it.isDigit() }
    }

    companion object {
        private const val MIN_PASSWORD_LENGTH = 8
    }
}