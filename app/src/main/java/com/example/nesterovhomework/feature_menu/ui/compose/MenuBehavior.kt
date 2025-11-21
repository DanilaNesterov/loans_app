package com.example.nesterovhomework.feature_menu.ui.compose

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_menu.presentation.MenuEffect
import kotlinx.coroutines.flow.Flow

@Composable
fun MenuBehavior(
    effects: Flow<MenuEffect>,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToSpecialOffer: () -> Unit,
    onNavigateToBankBranch: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToLanguage: () -> Unit,
    onNavigateToAuth: () -> Unit,
    snackbarHostState: SnackbarHostState
) {
    LaunchedEffect(effects) {
        effects.collect { effect ->
            when (effect) {
                is MenuEffect.NavigateToLoanHistory  -> onNavigateToLoanHistory()
                is MenuEffect.NavigateToSpecialOffer -> onNavigateToSpecialOffer()
                is MenuEffect.NavigateToBankBranch   -> onNavigateToBankBranch()
                is MenuEffect.NavigateToHelp         -> onNavigateToHelp()
                is MenuEffect.NavigateToLanguage     -> onNavigateToLanguage()
                is MenuEffect.NavigateToAuth         -> onNavigateToAuth()
                is MenuEffect.ShowMessage            -> {
                    val errorText = when (effect.message) {
                        is ErrorMessage.BadRequest,
                        is ErrorMessage.NoInternet,
                        is ErrorMessage.NotFound,
                        is ErrorMessage.Server,
                        is ErrorMessage.Timeout,
                        is ErrorMessage.Unknown -> "Неизвестная ошибка: ${effect.message}"
                    }
                    snackbarHostState.showSnackbar(errorText)
                }
            }
        }
    }
}