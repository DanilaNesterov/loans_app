package com.example.nesterovhomework.feature_home.loan_amount.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsState

@Composable
fun LoanConditionsInfo(
    state: LoanConditionsState.Content,
    modifier: Modifier = Modifier
) {
    val loanConditions = state.loanConditions

    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier
    ) {
        Text(
            text = "Условия",
            color = AppTheme.colors.fontSecondary,
            style = MaterialTheme.typography.labelSmall
        )

        Text(
            text = "Под ${loanConditions.percent} % на ${loanConditions.period} дней",
            style = MaterialTheme.typography.bodyLarge,
            color = AppTheme.colors.fontPrimary,
        )
    }
}