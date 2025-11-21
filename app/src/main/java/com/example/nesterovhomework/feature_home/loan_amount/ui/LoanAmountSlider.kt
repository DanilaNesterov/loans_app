package com.example.nesterovhomework.feature_home.loan_amount.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.Slider
import androidx.compose.material.SliderDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.nesterovhomework.core_loans.domain.model.LoanConditions
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsEvent
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoanAmountSlider(
    state: LoanConditionsState.Content,
    onEvent: (LoanConditionsEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Slider(
            value = state.amount,
            onValueChange = { newAmount ->
                onEvent(LoanConditionsEvent.AmountChanged(newAmount))
            },
            valueRange = 0f..state.loanConditions.maxAmount.toFloat(),
            colors = SliderDefaults.colors(
                activeTrackColor = AppTheme.colors.backgroundInvert,
                inactiveTrackColor = AppTheme.colors.backgroundSecondary,
                thumbColor = AppTheme.colors.backgroundInvert
            ),
            modifier = modifier,
        )

        LoanSliderValueRange(state = state)
    }
}

@Composable
fun LoanSliderValueRange(
    state: LoanConditionsState.Content,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "0 ₽",
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.fontSecondary
            )

            Text(
                text = "${state.loanConditions.maxAmount} ₽",
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.fontSecondary
            )
        }

        HorizontalDivider(color = AppTheme.colors.backgroundSecondary)
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanAmountSliderPreview() {
    NesterovHomeworkTheme {
        LoanAmountSlider(
            state = LoanConditionsState.Content(
                amount = 7000f,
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