package com.example.feature_auth.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import com.example.core_ui.R
import com.example.core_ui.model.ErrorMessage
import com.example.feature_auth.presentation.AuthEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun AuthBehavior(
    snackbarHostState: SnackbarHostState,
    effects: Flow<AuthEffect>,
    onNavigateToHome: () -> Unit,
    onNavigateToOnboarding: () -> Unit
) {
    val context = LocalContext.current

    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is AuthEffect.NavigateToHome       -> onNavigateToHome()
                is AuthEffect.NavigateToOnboarding -> onNavigateToOnboarding()
                is AuthEffect.ShowMessage          -> {
                    val errorText = when (effect.message) {
                        is ErrorMessage.NoInternet -> context.getString(
                            R.string.snackbar_error_no_internet
                        )
                        is ErrorMessage.Timeout    -> context.getString(
                            R.string.snackbar_error_timeout
                        )
                        is ErrorMessage.NotFound   -> context.getString(
                            R.string.snackbar_error_user_not_found
                        )
                        is ErrorMessage.Server     -> context.getString(
                            R.string.snackbar_error_server
                        )
                        is ErrorMessage.BadRequest -> context.getString(
                            R.string.snackbar_error_user_bad_request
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