package com.example.nesterovhomework.feature_home.recent_loans.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nesterovhomework.core_ui.compose.LoadingScreen
import com.example.nesterovhomework.core_ui.compose.LoanList
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansEvent
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansState
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansViewModel

@Composable
fun RecentLoansCardComponent(
    viewModel: RecentLoansViewModel,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier

) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    RecentLoansCardContent(
        state = state,
        onEvent = viewModel::onEvent,
        modifier = modifier
    )

    RecentLoansCardBehavior(
        effects = viewModel.effects,
        onNavigateToLoanHistory = onNavigateToLoanHistory,
        onNavigateToLoanDetails = onNavigateToLoanDetails,
        snackbarHostState = snackbarHostState
    )
}

@Composable
private fun RecentLoansCardContent(
    state: RecentLoansState,
    onEvent: (RecentLoansEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (val state = state) {
        is RecentLoansState.Initial -> Unit
        is RecentLoansState.Loading -> LoadingScreen(modifier = modifier.fillMaxWidth())
        is RecentLoansState.Content -> {
            Column {
                Text(
                    text = "Мои займы",
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppTheme.colors.fontPrimary,
                    modifier = Modifier.padding(top = 24.dp)
                )

                RecentLoansCard(
                    state = state,
                    onEvent = onEvent,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun RecentLoansCard(
    state: RecentLoansState.Content,
    onEvent: (RecentLoansEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    if (state.loans.isNotEmpty()) {
        Card(
            colors = CardDefaults.cardColors(
                containerColor = AppTheme.colors.backgroundPrimary
            ),
            shape = MaterialTheme.shapes.large,
            modifier = modifier
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                LoanList(
                    loans = state.loans,
                    onLoanClick = { loan ->
                        onEvent(RecentLoansEvent.LoanClicked(loan.id))
                    },
                )

                Button(
                    onClick = {
                        onEvent(RecentLoansEvent.ShowLoanHistoryClicked)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AppTheme.colors.backgroundSecondary
                    ),
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Посмотреть все",
                        style = MaterialTheme.typography.bodyMedium,
                        color = AppTheme.colors.fontPrimary
                    )
                }
            }

        }
    } else {
        Text("Здесь будут отображаться ваши активные займы")
    }
}