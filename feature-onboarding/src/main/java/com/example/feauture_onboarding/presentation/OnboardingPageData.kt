package com.example.feauture_onboarding.presentation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class OnboardingPageData(
    @StringRes val titleRes: Int,
    @StringRes val textRes: Int,
    @DrawableRes val imageRes: Int
)