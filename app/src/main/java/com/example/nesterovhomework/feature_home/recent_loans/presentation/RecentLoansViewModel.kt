package com.example.nesterovhomework.feature_home.recent_loans.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.core_ui.model.ErrorMapper
import com.example.nesterovhomework.core_loans.data.mapper.LoanUiMapper
import com.example.nesterovhomework.core_loans.domain.usecase.GetLoansHistoryUseCase
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class RecentLoansViewModel @Inject constructor(
    private val getLoansHistoryUseCase: GetLoansHistoryUseCase,
    private val loanUiMapper: LoanUiMapper,
    private val errorMapper: ErrorMapper
) : ViewModel() {

    private val _state = MutableStateFlow<RecentLoansState>(RecentLoansState.Initial)
    val state = _state.asStateFlow()

    private val _effects = MutableSharedFlow<RecentLoansEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(RecentLoansEffect.ShowMessage(error))
        }
    }

    fun onEvent(event: RecentLoansEvent) {
        when (event) {
            is RecentLoansEvent.ShowLoanHistoryClicked -> onShowLoanHistoryClicked()
            is RecentLoansEvent.LoanClicked            -> onLoanClicked(event.id)
            is RecentLoansEvent.ScreenFocused          -> getRecentLoans()
        }
    }

    private fun onLoanClicked(id: Long) {
        val currentState = _state.value
        if (currentState !is RecentLoansState.Content) return

        viewModelScope.launch {
            _effects.emit(RecentLoansEffect.NavigateToLoanDetails(id))
        }
    }

    private fun onShowLoanHistoryClicked() {
        val currentState = _state.value
        if (currentState !is RecentLoansState.Content) return

        viewModelScope.launch(coroutineExceptionHandler) {
            _effects.emit(RecentLoansEffect.NavigateToLoanHistory)
        }
    }

    private fun getRecentLoans() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {

            _state.value = RecentLoansState.Loading

            val loanHistory = getLoansHistoryUseCase()

            val loanHistoryUi = loanHistory
                .take(3)
                .map { loanUiMapper.toUi(it) }

            _state.value = RecentLoansState.Content(loanHistoryUi)
        }
    }
}