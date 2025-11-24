package com.example.feature_loan_history.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.core_ui.R
import com.example.core_ui.model.ErrorMessage
import com.example.feature_loan_history.presentation.LoanHistoryEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanHistoryBehavior(
    effects: Flow<LoanHistoryEffect>,
    onNavigateToLoanDetails: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is LoanHistoryEffect.NavigateToLoanDetails -> {
                    onNavigateToLoanDetails(effect.id)
                }

                is LoanHistoryEffect.ShowErrorMessage      -> {
                    val errorText = when (effect.message) {
                        is ErrorMessage.NoInternet -> context.getString(
                            R.string.snackbar_error_no_internet
                        )
                        is ErrorMessage.Timeout    -> context.getString(
                            R.string.snackbar_error_timeout
                        )
                        is ErrorMessage.NotFound   -> context.getString(
                            R.string.snackbar_error_not_found
                        )
                        is ErrorMessage.Server     -> context.getString(
                            R.string.snackbar_error_server
                        )
                        is ErrorMessage.BadRequest -> context.getString(
                            R.string.snackbar_error_bad_request
                        )
                        is ErrorMessage.Unknown    -> context.getString(
                            R.string.snackbar_error_unknown,
                            effect.message.message
                        )
                    }
                    snackbarHostState.showSnackbar(errorText)
                }

                is LoanHistoryEffect.ShowRefreshSuccessMessage ->
                    snackbarHostState.showSnackbar(context.getString(
                        com.example.feature_loan_history.R.string.refresh_data_success_message)
                    )
            }
        }
    }
}