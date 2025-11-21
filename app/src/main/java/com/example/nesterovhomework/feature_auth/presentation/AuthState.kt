package com.example.nesterovhomework.feature_auth.presentation

sealed interface AuthState {

    object Initial : AuthState

    object Loading : AuthState

    data class Content(
        val mode: AuthMode = AuthMode.LOGIN,
        val username: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val passwordVisible: Boolean = false,
        val isSubmitting: Boolean = false,
        val isAuthenticated: Boolean = false
    ) : AuthState
}

enum class AuthMode {
    LOGIN, REGISTER
}
