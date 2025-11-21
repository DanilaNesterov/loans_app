package com.example.nesterovhomework.feature_loan_details.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanDetailsBehavior(
    effects: Flow<LoanDetailsEffect>,
    snackbarHostState: SnackbarHostState
) {
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is LoanDetailsEffect.ShowMessage -> {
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