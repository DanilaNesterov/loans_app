package com.example.nesterovhomework.feature_home.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_ui.compose.TopBarWithHelp
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanAmountViewModel
import com.example.nesterovhomework.feature_home.loan_amount.ui.LoanAmountCardComponent
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansViewModel
import com.example.nesterovhomework.feature_home.recent_loans.ui.RecentLoansCardComponent

@Composable
fun HomeScreen(
    loanAmountViewModel: LoanAmountViewModel,
    recentLoansViewModel: RecentLoansViewModel,
    onNavigateToOnboarding: () -> Unit,
    onNavigateToCreateLoan: (LoanRequest) -> Unit,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopBarWithHelp(
                onHelpClick = onNavigateToOnboarding,
                title = "Главная"
            )
        },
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

            Text(
                text = "Сумма займа",
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary,
                modifier = Modifier.padding(top = 24.dp)
            )

            LoanAmountCardComponent(
                viewModel = loanAmountViewModel,
                onNavigateToCreateLoan = onNavigateToCreateLoan,
                snackbarHostState = snackbarHostState,
                modifier = Modifier.padding(top = 16.dp)
            )

            Text(
                text = "Мои займы",
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary,
                modifier = Modifier.padding(top = 24.dp)
            )

            Box(modifier = Modifier.height(260.dp)) {
                RecentLoansCardComponent(
                    viewModel = recentLoansViewModel,
                    onNavigateToLoanHistory = onNavigateToLoanHistory,
                    onNavigateToLoanDetails = onNavigateToLoanDetails,
                    snackbarHostState = snackbarHostState,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}