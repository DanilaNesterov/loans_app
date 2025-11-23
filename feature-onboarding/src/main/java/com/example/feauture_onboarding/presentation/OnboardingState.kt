package com.example.feauture_onboarding.presentation

data class OnboardingState(

    val currentPage: Int = 0,

    val pages: List<OnboardingPageData>,

    val isComplete: Boolean = false
)