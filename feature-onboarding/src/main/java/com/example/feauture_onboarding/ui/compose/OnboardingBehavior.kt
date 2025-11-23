package com.example.feauture_onboarding.ui.compose

import androidx.compose.foundation.pager.PagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.feauture_onboarding.presentation.OnboardingEffect
import com.example.feauture_onboarding.presentation.OnboardingState
import com.example.feauture_onboarding.presentation.OnboardingViewModel
import kotlinx.coroutines.flow.Flow

@Composable
fun OnboardingBehavior(
    effects: Flow<OnboardingEffect>,
    state: OnboardingState,
    pagerState: PagerState,
    onNavigateToHome: () -> Unit,
) {

    LaunchedEffect(state.currentPage) {
        pagerState.animateScrollToPage(state.currentPage)
    }

    LaunchedEffect(effects) {
        effects.collect { effect ->
            if (effect is OnboardingEffect.NavigateToHome) {
                onNavigateToHome()
            }
        }
    }
}