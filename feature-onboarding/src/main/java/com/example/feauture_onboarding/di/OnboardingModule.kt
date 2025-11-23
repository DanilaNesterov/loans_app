package com.example.feauture_onboarding.di

import androidx.lifecycle.ViewModel
import com.example.core_di.ViewModelKey
import com.example.feauture_onboarding.data.OnboardingPageProvider
import com.example.feauture_onboarding.data.OnboardingPageProviderImpl
import com.example.feauture_onboarding.presentation.OnboardingViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface OnboardingModule {

    @Binds
    fun bindOnboardingPageProvider(
        onboardingPageProviderImpl: OnboardingPageProviderImpl
    ): OnboardingPageProvider

    @Binds
    @IntoMap
    @ViewModelKey(OnboardingViewModel::class)
    fun bindOnboardingViewModel(onboardingViewModel: OnboardingViewModel): ViewModel
}