package com.example.feauture_onboarding.data

import com.example.feauture_onboarding.R
import com.example.feauture_onboarding.presentation.OnboardingPageData
import javax.inject.Inject

interface OnboardingPageProvider {
    fun getPages(): List<OnboardingPageData>
}

class OnboardingPageProviderImpl @Inject constructor(): OnboardingPageProvider {
    override fun getPages(): List<OnboardingPageData> {
        return listOf(
            OnboardingPageData(
                titleRes = R.string.onboarding_title_1,
                textRes = R.string.onboarding_text_1,
                imageRes = R.drawable.onboarding_1
            ),
            OnboardingPageData(
                titleRes = R.string.onboarding_title_2,
                textRes = R.string.onboarding_text_2,
                imageRes = R.drawable.onboarding_2
            ),
            OnboardingPageData(
                titleRes = R.string.onboarding_title_3,
                textRes = R.string.onboarding_text_3,
                imageRes = R.drawable.onboarding_3
            )
        )
    }
}