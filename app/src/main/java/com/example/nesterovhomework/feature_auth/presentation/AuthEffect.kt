package com.example.nesterovhomework.feature_auth.presentation

import com.example.nesterovhomework.core_ui.model.ErrorMessage

sealed interface AuthEffect {

    object NavigateToHome : AuthEffect

    object NavigateToOnboarding : AuthEffect

    data class ShowMessage(val message: ErrorMessage) : AuthEffect
}