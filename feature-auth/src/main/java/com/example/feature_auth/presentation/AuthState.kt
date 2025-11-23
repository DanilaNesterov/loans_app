package com.example.feature_auth.presentation

import com.example.core_ui.model.UiText

sealed interface AuthState {

    object Initial : AuthState

    object Loading : AuthState

    data class Content(
        val mode: AuthMode = AuthMode.LOGIN,
        val username: String = "",
        val usernameError: UiText? = null,
        val password: String = "",
        val passwordError: UiText? = null,
        val confirmPassword: String = "",
        val confirmPasswordError: UiText? = null,
        val passwordVisible: Boolean = false,
        val isSubmitting: Boolean = false,
        val isAuthenticated: Boolean = false
    ) : AuthState
}

enum class AuthMode {
    LOGIN, REGISTER
}
