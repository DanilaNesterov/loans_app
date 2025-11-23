package com.example.feature_loan_application.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.core_ui.model.ErrorMessage
import com.example.feature_loan_application.presentation.LoanApplicationEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanApplicationBehavior(
    effects: Flow<LoanApplicationEffect>,
    onNavigateToLoanRegistered: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is LoanApplicationEffect.NavigateToLoanRegisteredScreen -> {
                    onNavigateToLoanRegistered()
                }

                is LoanApplicationEffect.ShowMessage -> {
                    val errorText = when (effect.message) {
                        is ErrorMessage.BadRequest -> "Неверный запрос"
                        is ErrorMessage.NoInternet -> "Нет соединения с интернетом"
                        is ErrorMessage.NotFound   -> "Данные не найдены"
                        is ErrorMessage.Server     -> "Ошибка сервера"
                        is ErrorMessage.Timeout    -> "Превышено время ожидания"
                        is ErrorMessage.Unknown    -> "Неизвестная ошибка: ${effect.message.message}"
                    }
                    snackbarHostState.showSnackbar(errorText)
                }
            }
        }
    }
}