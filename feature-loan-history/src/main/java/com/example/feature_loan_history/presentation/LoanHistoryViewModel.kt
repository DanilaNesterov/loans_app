package com.example.feature_loan_history.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_loans.data.mapper.LoanUiMapper
import com.example.core_loans.domain.usecase.GetLoansHistoryUseCase
import com.example.core_ui.model.ErrorMapper
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanHistoryViewModel @Inject constructor(
    private val getLoansHistoryUseCase: GetLoansHistoryUseCase,
    private val loanUiMapper: LoanUiMapper,
    private val errorMapper: ErrorMapper
): ViewModel() {

    private val _state = MutableStateFlow<LoanHistoryState>(LoanHistoryState.Initial)
    val state = _state.asStateFlow()

    private val _effects = MutableSharedFlow<LoanHistoryEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(LoanHistoryEffect.ShowErrorMessage(error))
        }
    }

    fun onEvent(event: LoanHistoryEvent) {
        when (event) {
            is LoanHistoryEvent.LoanClicked   -> onLoanClicked(event.id)
            is LoanHistoryEvent.PullToRefresh -> refreshLoanHistory()
            is LoanHistoryEvent.ScreenFocused -> loadLoanHistory()
        }

    }

    private fun onLoanClicked(id: Long) {
        val currentState = _state.value
        if (currentState !is LoanHistoryState.Content) return

        viewModelScope.launch(coroutineExceptionHandler) {
            _effects.emit(LoanHistoryEffect.NavigateToLoanDetails(id))
        }
    }

    private fun refreshLoanHistory() {
        val currentState = _state.value
        if (currentState !is LoanHistoryState.Content) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {

            _state.value = LoanHistoryState.Refreshing(currentState.loans)

            val loanHistory = getLoansHistoryUseCase()
            val loanHistoryUi = loanHistory.map {loanUiMapper.toUi(it) }

            _state.value = LoanHistoryState.Content(loanHistoryUi)

            _effects.emit(LoanHistoryEffect.ShowRefreshSuccessMessage)
        }
    }

    private fun loadLoanHistory() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {

            _state.value = LoanHistoryState.Loading

            val loanHistory = getLoansHistoryUseCase()

            val loanHistoryUi = loanHistory.map {loanUiMapper.toUi(it)}

            _state.value = LoanHistoryState.Content(loanHistoryUi)
        }
    }
}