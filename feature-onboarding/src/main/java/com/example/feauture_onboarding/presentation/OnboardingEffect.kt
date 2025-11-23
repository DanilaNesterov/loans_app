package com.example.feauture_onboarding.presentation

sealed interface OnboardingEffect {

    object NavigateToHome : OnboardingEffect
}