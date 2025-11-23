package com.example.feature_auth.usecase

import androidx.core.text.isDigitsOnly
import com.example.feature_auth.R
import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import javax.inject.Inject

class ValidateUsernameUseCase @Inject constructor() {

    private val usernameRegex = Regex("^[a-zA-Z0-9]+$")

    operator fun invoke(username: String): ValidationResult {
        if (username.isBlank()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.username_text_field_error_blank)
            )
        }

        if (username.length !in USERNAME_LENGTH) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.username_text_field_error_length)
            )
        }

        if (!usernameRegex.matches(username)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.text_field_error_only_letters_and_digits)
            )
        }

        if (username.isDigitsOnly()) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.username_text_field_error_only_digits)
            )
        }

        if (startWithDigit(username)) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(R.string.username_text_field_error_start_with_digit)
            )
        }

        return ValidationResult(successful = true)
    }

    private fun startWithDigit(username: String): Boolean =
        username.first().isDigit()

    companion object {
        private val USERNAME_LENGTH = 4..16
    }
}