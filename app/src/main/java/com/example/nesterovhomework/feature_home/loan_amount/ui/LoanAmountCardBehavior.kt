package com.example.nesterovhomework.feature_home.loan_amount.ui

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun LoanAmountCardBehavior(
    effects: Flow<LoanConditionsEffect>,
    onNavigateToCreateLoan: (LoanRequest) -> Unit,
    snackbarHostState: SnackbarHostState
) {
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is LoanConditionsEffect.NavigateToCreateLoan -> {
                    onNavigateToCreateLoan(effect.loanRequest)
                }

                is LoanConditionsEffect.ShowMessage -> {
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