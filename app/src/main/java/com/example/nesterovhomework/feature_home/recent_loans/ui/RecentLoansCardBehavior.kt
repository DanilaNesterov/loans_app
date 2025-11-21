package com.example.nesterovhomework.feature_home.recent_loans.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun RecentLoansCardBehavior(
    effects: Flow<RecentLoansEffect>,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToLoanDetails: (Long) -> Unit,
    snackbarHostState: SnackbarHostState
) {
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
