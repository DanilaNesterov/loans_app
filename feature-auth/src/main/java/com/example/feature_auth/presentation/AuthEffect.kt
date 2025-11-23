package com.example.feature_auth.presentation

import com.example.core_ui.model.ErrorMessage

sealed interface AuthEffect {

    object NavigateToHome : AuthEffect

    object NavigateToOnboarding : AuthEffect

    data class ShowMessage(val message: ErrorMessage) : AuthEffect
}