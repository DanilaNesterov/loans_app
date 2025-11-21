package com.example.nesterovhomework.feature_onboarding.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface OnboardingModule {
    @Binds
    @IntoMap
    @ViewModelKey(OnboardingViewModel::class)
    fun bindOnboardingViewModel(viewModel: OnboardingViewModel): ViewModel
}