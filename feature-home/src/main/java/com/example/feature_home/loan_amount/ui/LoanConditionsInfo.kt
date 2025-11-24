package com.example.feature_home.loan_amount.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.core_ui.theme.AppTheme
import com.example.feature_home.R
import com.example.feature_home.loan_amount.presentation.LoanAmountState

@Composable
fun LoanConditionsInfo(
    state: LoanAmountState.Content,
    modifier: Modifier = Modifier
) {
    val loanConditions = state.loanConditions

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.laon_amount_card_conditions_title),
            color = AppTheme.colors.fontSecondary,
            style = MaterialTheme.typography.labelSmall
        )

        Text(
            text = stringResource(
                R.string.loan_amount_card_conditions_text,
                loanConditions.percent,
                loanConditions.period
            ),
            style = MaterialTheme.typography.bodyLarge,
            color = AppTheme.colors.fontPrimary,
        )
    }
}