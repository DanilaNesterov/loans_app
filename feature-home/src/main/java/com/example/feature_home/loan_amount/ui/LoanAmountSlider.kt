package com.example.feature_home.loan_amount.ui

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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.core_loans.domain.model.LoanConditions
import com.example.core_ui.theme.AppTheme
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_home.R
import com.example.feature_home.loan_amount.presentation.LoanAmountEvent
import com.example.feature_home.loan_amount.presentation.LoanAmountState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoanAmountSlider(
    state: LoanAmountState.Content,
    onEvent: (LoanAmountEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Slider(
            value = state.amount.toFloat(),
            onValueChange = { newAmount ->
                onEvent(LoanAmountEvent.AmountChanged(newAmount))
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
    state: LoanAmountState.Content,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(R.string.loan_slider_value_range_min),
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.fontSecondary
            )

            Text(
                text = stringResource(
                    R.string.loan_slider_value_range_max,
                    state.loanConditions.maxAmount
                ),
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