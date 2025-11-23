package com.example.feature_auth.usecase

import com.example.feature_auth.R
import com.example.core_ui.model.UiText
import com.example.core_ui.model.ValidationResult
import javax.inject.Inject

class ValidateConfirmPasswordUseCase @Inject constructor() {
    operator fun invoke(password: String, confirmPassword: String): ValidationResult {

        if (password != confirmPassword) {
            return ValidationResult(
                successful = false,
                errorMessage = UiText.StringResource(
                    R.string.confirm_password_text_field_error_dont_match)
            )
        }

        return ValidationResult(successful = true)
    }
}