package com.example.nesterovhomework.feature_onboarding.ui.compose

import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingEffect
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingState
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingViewModel

@Composable
fun OnboardingBehavior(
    viewModel: OnboardingViewModel,
    state: OnboardingState,
    pagerState: PagerState,
    onNavigateToHome: () -> Unit,
) {

    LaunchedEffect(state.currentPage) {
        pagerState.animateScrollToPage(state.currentPage)
    }

    LaunchedEffect(Unit) {
        viewModel.effects.collect { effect ->
            when (effect) {
                OnboardingEffect.NavigateToHome -> onNavigateToHome()
            }
        }
    }
}