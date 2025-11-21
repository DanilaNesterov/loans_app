package com.example.nesterovhomework.feature_home.loan_amount.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_loans.domain.model.LoanConditions
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsEvent
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsState

@Composable
fun LoanAmountTextField(
    state: LoanConditionsState.Content,
    onEvent: (LoanConditionsEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        val focusRequester = remember { FocusRequester() }

        if (state.isEditing) {
            TextField(
                value = state.editAmount,
                onValueChange = { input ->
                    val filtered = input.filter { it.isDigit() }.take(6)
                    onEvent(LoanConditionsEvent.EditAmountChanged(filtered))
                },
                singleLine = true,
                textStyle = MaterialTheme.typography.headlineMedium.copy(
                    color = AppTheme.colors.fontPrimary
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { onEvent(LoanConditionsEvent.EditDone) }
                ),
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
                        backgroundColor = AppTheme.colors.fontPrimary,
                    )
                ),
                modifier = Modifier.focusRequester(focusRequester)
            )

            LaunchedEffect(Unit) {
                focusRequester.requestFocus()
            }

        } else {
            Text(
                text = "${state.amount.toInt()} ₽",
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary,
            )
        }

        IconButton(onClick = { onEvent(LoanConditionsEvent.EditClicked) }) {
            Icon(
                painter = painterResource(R.drawable.ic_edit),
                tint = AppTheme.colors.iconSecondary,
                contentDescription = null
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoanAmountInputPreview() {
    NesterovHomeworkTheme {
        LoanAmountTextField(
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