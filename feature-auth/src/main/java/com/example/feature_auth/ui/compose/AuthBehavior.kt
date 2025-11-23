package com.example.feature_auth.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is AuthEffect.NavigateToHome       -> onNavigateToHome()
                is AuthEffect.NavigateToOnboarding -> onNavigateToOnboarding()
                is AuthEffect.ShowMessage          -> {
                    val message = when (val error = effect.message) {
                        is ErrorMessage.NoInternet -> "Проверьте подключение к интернету"
                        is ErrorMessage.Timeout    -> "Превышено время ожидание"
                        is ErrorMessage.NotFound   -> "Пользователь не найден"
                        is ErrorMessage.Server     -> "Ошибка сервера"
                        is ErrorMessage.BadRequest -> "Пользователь с таким именем уже существует"
                        is ErrorMessage.Unknown    -> error.message ?: "Неизвестная ошибка"
                    }
                    snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
}