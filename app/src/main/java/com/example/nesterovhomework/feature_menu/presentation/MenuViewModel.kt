package com.example.nesterovhomework.feature_menu.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.feature_menu.usecase.LogoutUseCase
import com.example.nesterovhomework.core_loans.mapper.ErrorMapper
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class MenuViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase,
    private val errorMapper: ErrorMapper
) : ViewModel() {

    private val _state = MutableStateFlow(MenuState(isLogoutDialogVisible = false))
    val state = _state.asStateFlow()

    private val _effects = MutableSharedFlow<MenuEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(MenuEffect.ShowMessage(error))
        }
    }

    fun onEvent(event: MenuEvent) {
        when (event) {
            MenuEvent.LoanHistoryClicked   -> onMenuItemClicked(MenuEffect.NavigateToLoanHistory)
            MenuEvent.SpecialOfferClicked  -> onMenuItemClicked(MenuEffect.NavigateToSpecialOffer)
            MenuEvent.BankBranchClicked    -> onMenuItemClicked(MenuEffect.NavigateToBankBranch)
            MenuEvent.HelpClicked          -> onMenuItemClicked(MenuEffect.NavigateToHelp)
            MenuEvent.LanguageClicked      -> onMenuItemClicked(MenuEffect.NavigateToLanguage)
            MenuEvent.LogoutClicked        -> onLogoutClicked()
            MenuEvent.LogoutCancelClicked  -> onLogoutCancelClicked()
            MenuEvent.LogoutConfirmClicked -> onLogoutConfirmClicked()
        }
    }

    private fun onMenuItemClicked(menuEffect: MenuEffect) {
        viewModelScope.launch(coroutineExceptionHandler) {
            _effects.emit(menuEffect)
        }
    }

    private fun onLogoutClicked() {
        _state.value = MenuState(isLogoutDialogVisible = true)
    }

    private fun onLogoutCancelClicked() {
        _state.value = MenuState(isLogoutDialogVisible = false)
    }

    private fun onLogoutConfirmClicked() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            logoutUseCase()
            _effects.emit(MenuEffect.NavigateToAuth)
        }
    }
}