package com.example.nesterovhomework.feature_loan_details.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nesterovhomework.core_ui.compose.LoadingScreen
import com.example.nesterovhomework.core_ui.compose.TopBarWithBack
import com.example.nesterovhomework.core_ui.model.LoanUiModel
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsState
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsViewModel


@Composable
fun LoanDetailsScreen(
    viewModel: LoanDetailsViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopBarWithBack(
                title = "№ ${viewModel.loanId}",
                onBackClick = onNavigateBack,
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .background(color = AppTheme.colors.backgroundSecondary)
        ) {
            LoanDetailsContent(
                state = state,
                modifier = Modifier.fillMaxSize()
            )

            LoanDetailsBehavior(
                effects = viewModel.effects,
                snackbarHostState = snackbarHostState
            )
        }
    }
}

@Composable
private fun LoanDetailsContent(
    state: LoanDetailsState,
    modifier: Modifier = Modifier
) {
    when (state) {
        LoanDetailsState.Initial -> Unit
        LoanDetailsState.Loading -> LoadingScreen(modifier = modifier)
        is LoanDetailsState.Content -> {
            Column(modifier = modifier.padding(16.dp)) {
                val loan = state.loan

                LoanContactInfo(loan = loan)

                LoanParametersInfo(
                    loan = loan,
                    modifier = Modifier.padding(top = 16.dp)
                )

                LoanStatusInfo(
                    loan = loan,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }

    }
}

@Composable
private fun LoanStatusInfo(
    loan: LoanUiModel,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        modifier = modifier
            .fillMaxWidth()
    ) {
        LoanDetailRow(
            label = "Статус",
            value = loan.state,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
private fun LoanParametersInfo(
    loan: LoanUiModel,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            LoanDetailRow(
                label = "Номер займа",
                value = "№ ${loan.id}"
            )

            LoanDetailRow(
                label = "Дата оформления",
                value = loan.fullDate
            )

            LoanDetailRow(
                label = "Период (дней)",
                value = loan.period
            )

            LoanDetailRow(
                label = "Процент",
                value = "${loan.percent} %"
            )

            LoanDetailRow(
                label = "Сумма",
                value = "${loan.amount} ₽"
            )
        }
    }
}

@Composable
private fun LoanContactInfo(
    loan: LoanUiModel,
    modifier: Modifier = Modifier
) {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            LoanDetailRow(
                label = "Имя",
                value = loan.firstName,
            )

            LoanDetailRow(
                label = "Фамилия",
                value = loan.lastName,
            )

            LoanDetailRow(
                label = "Номер",
                value = "+ ${loan.phoneNumber}",
            )
        }
    }
}

@Composable
private fun LoanDetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = AppTheme.colors.fontSecondary
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = AppTheme.colors.fontPrimary
        )
    }
}