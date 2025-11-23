package com.example.feauture_onboarding.di

import com.example.feauture_onboarding.ui.fragment.OnboardingFragment
import dagger.Subcomponent

@Subcomponent(modules = [OnboardingModule::class])
interface OnboardingComponent {
    fun inject(fragment: OnboardingFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): OnboardingComponent
    }
}