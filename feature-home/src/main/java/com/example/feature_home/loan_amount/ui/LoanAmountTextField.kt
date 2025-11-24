package com.example.feature_home.loan_amount.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.core_loans.domain.model.LoanConditions
import com.example.core_ui.model.UiText
import com.example.core_ui.theme.AppTheme
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_home.R
import com.example.feature_home.loan_amount.presentation.LoanAmountEvent
import com.example.feature_home.loan_amount.presentation.LoanAmountState

@Composable
fun LoanAmountTextField(
    state: LoanAmountState.Content,
    errorText: UiText?,
    onEvent: (LoanAmountEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        val focusRequester = remember { FocusRequester() }

        LaunchedEffect(state.isEditing) {
            if (state.isEditing) {
                focusRequester.requestFocus()
            }
        }

        TextField(
            value = state.amountInput,
            onValueChange = { newValue ->
                onEvent(LoanAmountEvent.EditAmountChanged(newValue))
            },
            shape = MaterialTheme.shapes.large,
            enabled = state.isEditing,
            singleLine = true,
            textStyle = MaterialTheme.typography.headlineMedium.copy(
                color = AppTheme.colors.fontPrimary
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { onEvent(LoanAmountEvent.EditDone) }
            ),
            suffix = {
                Text(
                    text = stringResource(R.string.loan_amount_text_field_suffix),
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppTheme.colors.fontPrimary
                )
            },
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.ic_edit),
                    tint = AppTheme.colors.iconSecondary,
                    contentDescription = null
                )
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                errorContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
                cursorColor = AppTheme.colors.fontPrimary,
                selectionColors = TextSelectionColors(
                    handleColor = AppTheme.colors.fontPrimary,
                    backgroundColor = AppTheme.colors.fontPrimary
                )
            ),
            modifier = Modifier
                .focusRequester(focusRequester)
                .sizeIn(maxWidth = 180.dp)
                .clickable(
                    enabled = !state.isEditing,
                    onClick = { onEvent(LoanAmountEvent.EditClicked) }
                )
        )

        if (errorText != null) {
            Text(
                text = errorText.asString(),
                style = MaterialTheme.typography.labelSmall,
                color = AppTheme.colors.error
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanAmountInputPreview() {
    NesterovHomeworkTheme {
        LoanAmountTextField(
            state = LoanAmountState.Content(
                amount = 7000,
                loanConditions = LoanConditions(
                    maxAmount = 10000L,
                    percent = 30.0,
                    period = 12
                )
            ),
            onEvent = { },
            errorText = null
        )
    }
}