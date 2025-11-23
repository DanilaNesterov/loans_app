package com.example.feature_auth.presentation

sealed interface AuthState {

    object Initial : AuthState

    object Loading : AuthState

    data class Content(
        val mode: AuthMode = AuthMode.LOGIN,
        val username: String = "",
        val usernameError: String? = null,
        val password: String = "",
        val passwordError: String? = null,
        val confirmPassword: String = "",
        val confirmPasswordError: String? = null,
        val passwordVisible: Boolean = false,
        val isSubmitting: Boolean = false,
        val isAuthenticated: Boolean = false
    ) : AuthState
}

enum class AuthMode {
    LOGIN, REGISTER
}
