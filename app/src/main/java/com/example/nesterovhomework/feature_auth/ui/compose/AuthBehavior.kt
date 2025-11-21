package com.example.nesterovhomework.feature_auth.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_auth.presentation.AuthEffect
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
                        ErrorMessage.NoInternet -> "Проверьте подключение к интернету"
                        ErrorMessage.Timeout    -> "Превышено время ожидание"
                        ErrorMessage.NotFound   -> "Пользователь не найден"
                        ErrorMessage.Server     -> "Ошибка сервера"
                        ErrorMessage.BadRequest -> "Пользователь с таким именем уже существует"
                        is ErrorMessage.Unknown -> error.message ?: "Неизвестная ошибка"
                    }
                    snackbarHostState.showSnackbar(message)
                }
            }
        }
    }
}