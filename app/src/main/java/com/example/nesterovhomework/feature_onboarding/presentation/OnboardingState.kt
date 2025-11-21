package com.example.nesterovhomework.feature_onboarding.presentation

data class OnboardingState(

    val currentPage: Int = 0,

    val totalPages: Int = 3,

    val isComplete: Boolean = false
)