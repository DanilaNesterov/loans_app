package com.example.feature_home.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.compose.AppBottomNavBar
import com.example.core_ui.compose.BottomNavBarDestination
import com.example.core_ui.compose.TopBarWithHelp
import com.example.core_ui.theme.AppTheme
import com.example.feature_home.R
import com.example.feature_home.loan_amount.presentation.LoanAmountViewModel
import com.example.feature_home.loan_amount.ui.LoanAmountCardComponent
import com.example.feature_home.recent_loans.presentation.RecentLoansViewModel
import com.example.feature_home.recent_loans.ui.RecentLoansCardComponent

@Composable
fun HomeScreen(
    loanAmountViewModel: LoanAmountViewModel,
    recentLoansViewModel: RecentLoansViewModel,
    onNavigateToOnboarding: () -> Unit,
    onNavigateToCreateLoan: (LoanRequest) -> Unit,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToMenu: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopBarWithHelp(
                onHelpClick = onNavigateToOnboarding,
                title = stringResource(R.string.top_bar_titile)
            )
        },
        bottomBar = {
            AppBottomNavBar(
                currentRoute = BottomNavBarDestination.Home,
                onHomeClick = { },
                onMenuClick = { onNavigateToMenu() }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(color = AppTheme.colors.backgroundSecondary)
                .verticalScroll(rememberScrollState())
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            HomeBanner()

            LoanAmountCardComponent(
                viewModel = loanAmountViewModel,
                onNavigateToCreateLoan = onNavigateToCreateLoan,
                snackbarHostState = snackbarHostState,
            )

            RecentLoansCardComponent(
                viewModel = recentLoansViewModel,
                onNavigateToLoanHistory = onNavigateToLoanHistory,
                onNavigateToLoanDetails = onNavigateToLoanDetails,
                snackbarHostState = snackbarHostState,
                modifier = Modifier.sizeIn(maxHeight = 320.dp)
            )
        }
    }
}