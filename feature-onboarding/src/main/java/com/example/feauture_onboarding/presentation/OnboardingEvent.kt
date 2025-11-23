package com.example.feauture_onboarding.presentation

sealed interface OnboardingEvent {

    object NextClicked : OnboardingEvent

    object BackClicked : OnboardingEvent

    object CompleteClicked : OnboardingEvent

    data class OnPageChanged(val page: Int) : OnboardingEvent
}