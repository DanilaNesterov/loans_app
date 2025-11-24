package com.example.feature_home.recent_loans.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.core_ui.R
import com.example.core_ui.model.ErrorMessage
import com.example.feature_home.recent_loans.presentation.RecentLoansEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun RecentLoansCardBehavior(
    effects: Flow<RecentLoansEffect>,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is RecentLoansEffect.NavigateToLoanDetails -> {
                    onNavigateToLoanDetails(effect.id)
                }

                is RecentLoansEffect.NavigateToLoanHistory -> {
                    onNavigateToLoanHistory()
                }

                is RecentLoansEffect.ShowMessage -> {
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
            }
        }
    }
}
