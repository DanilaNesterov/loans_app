package com.example.feauture_onboarding.ui.compose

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
import com.example.core_ui.compose.TopBarWithClose
import com.example.core_ui.theme.AppTheme
import com.example.feauture_onboarding.presentation.OnboardingEvent
import com.example.feauture_onboarding.presentation.OnboardingPageData
import com.example.feauture_onboarding.presentation.OnboardingViewModel

@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val pagerState = rememberPagerState(pageCount = { state.pages.size })

    OnboardingBehavior(
        effects = viewModel.effects,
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
                OnboardingPage(
                    currentPage = page,
                    pages = state.pages
                )
            }

            PageControls(
                currentPage = state.currentPage,
                totalPages = state.pages.size,
                onNextClick = { viewModel.onEvent(OnboardingEvent.NextClicked) },
                onBackClick = { viewModel.onEvent(OnboardingEvent.BackClicked) },
                onCompleteClick = { viewModel.onEvent(OnboardingEvent.CompleteClicked) }
            )
        }
    }
}

@Composable
fun OnboardingPage(
    currentPage: Int,
    pages: List<OnboardingPageData>
) {
    val page = pages[currentPage]
    OnboardingPagerContent(
        titleRes = page.titleRes,
        textRes = page.textRes,
        imageRes = page.imageRes,
        modifier = Modifier.fillMaxSize()
    )
}