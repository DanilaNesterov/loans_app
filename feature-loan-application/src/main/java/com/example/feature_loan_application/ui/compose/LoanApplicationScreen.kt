package com.example.feature_loan_application.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.core_ui.compose.AppBottomNavBar
import com.example.core_ui.compose.BottomNavBarDestination
import com.example.core_ui.compose.LoadingScreen
import com.example.core_ui.compose.TopBarWithBack
import com.example.core_ui.model.UiText
import com.example.core_ui.theme.AppTheme
import com.example.feature_loan_application.R
import com.example.feature_loan_application.presentation.LoanApplicationEvent
import com.example.feature_loan_application.presentation.LoanApplicationState
import com.example.feature_loan_application.presentation.LoanApplicationViewModel

@Composable
fun LoanApplicationScreen(
    viewModel: LoanApplicationViewModel,
    onNavigateToBack: () -> Unit,
    onNavigateToLoanRegistered: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopBarWithBack(
                title = stringResource(R.string.top_bar_title),
                onBackClick = onNavigateToBack,
            )
        },
        bottomBar = {
            Column {
                ApplyLoanButton(
                    onEvent = viewModel::onEvent,
                    modifier = Modifier.padding(16.dp)
                )
                AppBottomNavBar(
                    currentRoute = BottomNavBarDestination.Home,
                    onHomeClick = { onNavigateToHome() },
                    onMenuClick = { onNavigateToMenu() }
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .background(
                    color = AppTheme.colors.backgroundPrimary
                )
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            LoanApplicationContent(
                state = state,
                onEvent = viewModel::onEvent,
                modifier = Modifier.padding(16.dp)
            )

            LoanApplicationBehavior(
                effects = viewModel.effects,
                onNavigateToLoanRegistered = onNavigateToLoanRegistered,
                snackbarHostState = snackbarHostState
            )
        }
    }
}

@Composable
private fun ApplyLoanButton(
    onEvent: (LoanApplicationEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = {
            onEvent(LoanApplicationEvent.ApplyLoanClicked)
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = AppTheme.colors.primary
        ),
        shape = MaterialTheme.shapes.medium,
        modifier = modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.loan_application_form_button_text),
            style = MaterialTheme.typography.bodyMedium,
            color = AppTheme.colors.fontPrimary
        )
    }
}

@Composable
private fun LoanApplicationContent(
    state: LoanApplicationState,
    onEvent: (LoanApplicationEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (state) {
        is LoanApplicationState.Content -> {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                Text(
                    text = stringResource(R.string.loan_application_form_title),
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppTheme.colors.fontPrimary
                )

                LoanApplicationTextField(
                    value = state.loanRequest.firstName,
                    onValueChange = { newValue ->
                        val filtered = newValue.filter { it.isLetter() }
                        onEvent(LoanApplicationEvent.FirstNameChanged(filtered))
                    },
                    label = stringResource(R.string.first_name_text_field_label),
                    errorText = state.firstNameError,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                LoanApplicationTextField(
                    value = state.loanRequest.lastName,
                    onValueChange = { newValue ->
                        val filtered = newValue.filter { it.isLetter() }
                        onEvent(LoanApplicationEvent.LastNameChanged(filtered))
                    },
                    label = stringResource(R.string.last_name_text_field_label),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Next
                    ),
                    errorText = state.lastNameError,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                LoanApplicationTextField(
                    value = state.loanRequest.phoneNumber,
                    onValueChange = { newValue ->
                        val filtered = newValue.filter { it.isDigit() }.take(11)
                        onEvent(LoanApplicationEvent.PhoneNumberChanged(filtered))
                    },
                    errorText = state.phoneNumberError,
                    label = stringResource(R.string.phone_number_text_field_label),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Phone,
                        imeAction = ImeAction.Done
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )

                LoanApplicationInfoText(Modifier.padding(top = 8.dp))
            }
        }

        is LoanApplicationState.Loading -> LoadingScreen(modifier.fillMaxSize())
        is LoanApplicationState.Initial -> Unit
    }
}


@Composable
private fun LoanApplicationInfoText(modifier: Modifier = Modifier) {
    Text(
        text = stringResource(R.string.loan_application_info_text),
        style = MaterialTheme.typography.labelSmall,
        color = AppTheme.colors.fontSecondary,
        modifier = modifier
    )
}

@Composable
private fun LoanApplicationTextField(
    value: String,
    label: String,
    errorText: UiText?,
    onValueChange: (String) -> Unit,
    keyboardOptions: KeyboardOptions,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { newValue ->
            onValueChange(newValue)
        },
        supportingText = {
            if (errorText != null) {
                Text(
                    text = errorText.asString(),
                    style = MaterialTheme.typography.labelSmall,
                    color = AppTheme.colors.error
                )
            }
        },
        shape = MaterialTheme.shapes.medium,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = AppTheme.colors.fontSecondary
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = AppTheme.colors.fontPrimary,
            cursorColor = AppTheme.colors.fontPrimary,
            selectionColors = TextSelectionColors(
                handleColor = AppTheme.colors.fontPrimary,
                backgroundColor = AppTheme.colors.fontPrimary
            ),

            focusedBorderColor = AppTheme.colors.borderPrimary,
            unfocusedBorderColor = AppTheme.colors.borderPrimary,

            focusedContainerColor = AppTheme.colors.backgroundPrimary,
            unfocusedContainerColor = AppTheme.colors.backgroundPrimary,
        ),
        singleLine = true,
        keyboardOptions = keyboardOptions,
        modifier = modifier.fillMaxWidth()
    )
}