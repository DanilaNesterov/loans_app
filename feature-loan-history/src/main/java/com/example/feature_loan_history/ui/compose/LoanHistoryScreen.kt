package com.example.feature_loan_history.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_ui.compose.LoadingScreen
import com.example.core_ui.compose.LoanList
import com.example.core_ui.compose.TopBarWithBack
import com.example.core_ui.theme.AppTheme
import com.example.feature_loan_history.presentation.LoanHistoryEvent
import com.example.feature_loan_history.presentation.LoanHistoryEvent.LoanClicked
import com.example.feature_loan_history.presentation.LoanHistoryState
import com.example.feature_loan_history.presentation.LoanHistoryViewModel
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.ui.res.stringResource
import com.example.core_ui.compose.AppBottomNavBar
import com.example.core_ui.compose.BottomNavBarDestination
import com.example.feature_loan_history.R

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun LoanHistoryScreen(
    viewModel: LoanHistoryViewModel,
    onNavigateToBack: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToMenu: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    modifier: Modifier = Modifier

) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    val isRefreshing = state is LoanHistoryState.Refreshing

    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = { viewModel.onEvent(LoanHistoryEvent.PullToRefresh) }
    )

    Scaffold(
        topBar = {
            TopBarWithBack(
                title = stringResource(R.string.loan_history_top_bar_title),
                onBackClick = onNavigateToBack
            )
        },
        bottomBar = {
            AppBottomNavBar(
                currentRoute = BottomNavBarDestination.Menu,
                onHomeClick = { onNavigateToHome() },
                onMenuClick = { onNavigateToMenu() }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .pullRefresh(pullRefreshState)
                .background(color = AppTheme.colors.backgroundPrimary)
        ) {
            LoanHistoryContent(
                state = state,
                onEvent = viewModel::onEvent,
                modifier = Modifier.fillMaxSize()
            )

            PullRefreshIndicator(
                refreshing = isRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter),
            )
        }

        LoanHistoryBehavior(
            effects = viewModel.effects,
            onNavigateToLoanDetails = onNavigateToLoanDetails,
            snackbarHostState = snackbarHostState
        )
    }
}

@Composable
private fun LoanHistoryContent(
    state: LoanHistoryState,
    onEvent: (LoanHistoryEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (state) {
        is LoanHistoryState.Initial    -> Unit

        is LoanHistoryState.Loading    -> LoadingScreen(modifier = modifier.fillMaxSize())

        is LoanHistoryState.Refreshing -> {
            LoanList(
                loans = state.loans,
                onLoanClick = { loan ->
                    onEvent(LoanClicked(loan.id))
                },
                modifier = modifier.fillMaxSize()
            )
        }

        is LoanHistoryState.Content -> {
            LoanList(
                loans = state.loans,
                onLoanClick = { loan ->
                    onEvent(LoanClicked(loan.id))
                },
                modifier = modifier.fillMaxSize()
            )
        }
    }
}
