package com.example.feature_auth.usecase

import com.example.core_auth.domain.Auth
import com.example.feature_auth.presentation.ValidationResult
import javax.inject.Inject

class ValidateUsernameUseCase @Inject constructor() {
    suspend operator fun invoke(username: String): ValidationResult =
        if (username.isBlank()) {
            ValidationResult(
                successful = false,
                errorMessage = "Логин не может быть пустым"
            )
        }

}