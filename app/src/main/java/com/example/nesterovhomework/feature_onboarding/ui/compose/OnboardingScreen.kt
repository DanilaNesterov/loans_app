package com.example.nesterovhomework.feature_onboarding.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_ui.compose.TopBarWithClose
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingEvent
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingViewModel

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val pagerState = rememberPagerState(pageCount = { state.totalPages })

    OnboardingBehavior(
        viewModel = viewModel,
        pagerState = pagerState,
        onNavigateToHome = { onNavigateToHome() },
        state = state
    )

    Scaffold(
        topBar = {
            TopBarWithClose(
                onCloseClick = { onNavigateToHome() }
            )
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = AppTheme.colors.backgroundPrimary)
                .padding(innerPadding)
        ) {
            HorizontalPager(
                state = pagerState,
                userScrollEnabled = false,
                modifier = Modifier.weight(1f)
            ) { page ->
                OnboardingPage(page)
            }

            PageControls(
                currentPage = state.currentPage,
                totalPages = state.totalPages,
                onNextClick = { viewModel.onEvent(OnboardingEvent.NextClicked) },
                onBackClick = { viewModel.onEvent(OnboardingEvent.BackClicked) },
                onCompleteClick = { viewModel.onEvent(OnboardingEvent.CompleteClicked) }
            )
        }
    }
}

@Composable
private fun OnboardingPage(page: Int) {
    when (page) {
        0 -> OnboardingPagerContent(
            titleRes = R.string.onboarding_title_1,
            textRes = R.string.onboarding_text_1,
            imageRes = R.drawable.onboarding_1,
            modifier = Modifier.fillMaxSize()
        )

        1 -> OnboardingPagerContent(
            titleRes = R.string.onboarding_title_2,
            textRes = R.string.onboarding_text_2,
            imageRes = R.drawable.onboarding_2,
            modifier = Modifier.fillMaxSize()
        )

        2 -> OnboardingPagerContent(
            titleRes = R.string.onboarding_title_3,
            textRes = R.string.onboarding_text_3,
            imageRes = R.drawable.onboarding_3,
            modifier = Modifier.fillMaxSize()
        )
    }
}

