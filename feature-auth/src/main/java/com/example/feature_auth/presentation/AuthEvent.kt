package com.example.feature_auth.presentation

sealed interface AuthEvent {

    data class ModeChanged(val mode: AuthMode) : AuthEvent

    data class UsernameChanged(val username: String) : AuthEvent

    data class PasswordChanged(val password: String) : AuthEvent

    data class ConfirmPasswordChanged(val confirmPassword: String) : AuthEvent

    data class PasswordVisibilityChanged(val isVisible: Boolean) : AuthEvent

    data object LoginClicked : AuthEvent

    data object RegisterClicked : AuthEvent

    data object ScreenFocused : AuthEvent
}