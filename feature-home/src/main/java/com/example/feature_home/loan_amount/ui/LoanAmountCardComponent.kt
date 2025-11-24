package com.example.feature_home.loan_amount.ui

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_loans.domain.model.LoanConditions
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.compose.LoadingScreen
import com.example.core_ui.theme.AppTheme
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_home.R
import com.example.feature_home.loan_amount.presentation.LoanAmountEvent
import com.example.feature_home.loan_amount.presentation.LoanAmountState
import com.example.feature_home.loan_amount.presentation.LoanAmountViewModel
import com.example.feature_home.ui.compose.ErrorCard
import com.example.feature_home.ui.compose.LoadingCard

@Composable
fun LoanAmountCardComponent(
    viewModel: LoanAmountViewModel,
    onNavigateToCreateLoan: (LoanRequest) -> Unit,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LoanAmountCardContent(
        state = state,
        onEvent = viewModel::onEvent,
        modifier = modifier
    )

    LoanAmountCardBehavior(
        effects = viewModel.effects,
        onNavigateToCreateLoan = onNavigateToCreateLoan,
        snackbarHostState = snackbarHostState
    )
}

@Composable
private fun LoanAmountCardContent(
    state: LoanAmountState,
    onEvent: (LoanAmountEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (val state = state) {

        is LoanAmountState.Initial -> Unit

        is LoanAmountState.Error   -> ErrorCard(
            onRetryClick = { onEvent(LoanAmountEvent.RetryClicked) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        is LoanAmountState.Loading -> LoadingCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
        )

        is LoanAmountState.Content -> {
            Column {
                Text(
                    text = stringResource(R.string.loan_amount_card_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppTheme.colors.fontPrimary,
                    modifier = Modifier.padding(top = 24.dp)
                )

                LoanConditionsCard(
                    state = state,
                    onEvent = onEvent,
                    modifier = modifier.padding(top = 16.dp)
                )
            }
        }
    }
}

@Composable
private fun LoanConditionsCard(
    state: LoanAmountState.Content,
    onEvent: (LoanAmountEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        shape = MaterialTheme.shapes.large,
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            LoanAmountTextField(
                state = state,
                onEvent = onEvent,
                errorText = state.amountError,
            )

            LoanAmountSlider(
                state = state,
                onEvent = onEvent,
                modifier = Modifier.fillMaxWidth()
            )

            LoanConditionsInfo(
                state = state,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            )

            Button(
                onClick = { onEvent(LoanAmountEvent.ContinueClicked) },
                colors = ButtonDefaults.buttonColors(containerColor = AppTheme.colors.primary),
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp)
            ) {
                Text(
                    text = stringResource(R.string.loan_amount_card_button_text),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppTheme.colors.fontPrimary
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanConditionsCardPreview() {
    NesterovHomeworkTheme {
        LoanConditionsCard(
            state = LoanAmountState.Content(
                amount = 7000,
                loanConditions = LoanConditions(
                    maxAmount = 10000L,
                    percent = 30.0,
                    period = 12
                )
            ),
            onEvent = { },
        )
    }
}