package com.example.nesterovhomework.feature_loan_history.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_loan_history.presentation.LoanHistoryEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanHistoryBehavior(
    effects: Flow<LoanHistoryEffect>,
    onNavigateToLoanDetails: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {

                is LoanHistoryEffect.NavigateToLoanDetails -> {
                    onNavigateToLoanDetails(effect.id)
                }

                is LoanHistoryEffect.ShowMessage -> {
                    val errorText = when (effect.message) {
                        ErrorMessage.BadRequest -> "Неверный запрос"
                        ErrorMessage.NoInternet -> "Нет соединения с интернетом"
                        ErrorMessage.NotFound   -> "Данные не найдены"
                        ErrorMessage.Server     -> "Ошибка сервера"
                        ErrorMessage.Timeout    -> "Превышено время ожидания"
                        is ErrorMessage.Unknown -> "Неизвестная ошибка: ${effect.message.message}"
                    }
                    snackbarHostState.showSnackbar(errorText)
                }
            }
        }
    }
}