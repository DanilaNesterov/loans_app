package com.example.feature_loan_details.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.core_ui.R
import com.example.core_ui.model.ErrorMessage
import com.example.feature_loan_details.presentation.LoanDetailsEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanDetailsBehavior(
    effects: Flow<LoanDetailsEffect>,
    snackbarHostState: SnackbarHostState
) {
    val context = LocalContext.current

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is LoanDetailsEffect.ShowMessage -> {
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