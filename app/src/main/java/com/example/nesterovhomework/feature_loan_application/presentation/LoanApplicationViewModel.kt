package com.example.nesterovhomework.feature_loan_application.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_ui.model.ErrorMapper
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_loan_application.usecase.CreateLoanRequestUseCase
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanApplicationViewModel @Inject constructor(
    private val createLoanRequestUseCase: CreateLoanRequestUseCase,
    private val errorMapper: ErrorMapper,
    private val loanRequest: LoanRequest?
) : ViewModel() {

    private val _state = MutableStateFlow<LoanApplicationState>(LoanApplicationState.Initial)
    val state: StateFlow<LoanApplicationState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<LoanApplicationEffect>()
    val effects: SharedFlow<LoanApplicationEffect> = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(LoanApplicationEffect.ShowMessage(error))
            val current = _state.value
            if (current is LoanApplicationState.Loading) {
                if (loanRequest != null) {
                    _state.value = LoanApplicationState.Content(loanRequest)
                }
            }
        }
    }

    fun onEvent(event: LoanApplicationEvent) {
        when (event) {
            is LoanApplicationEvent.FirstNameChanged   -> onFormChanged { it.copy(firstName = event.firstName) }

            is LoanApplicationEvent.LastNameChanged    -> onFormChanged { it.copy(lastName = event.lastName) }

            is LoanApplicationEvent.PhoneNumberChanged -> onFormChanged { it.copy(phoneNumber = event.phoneNumber) }

            is LoanApplicationEvent.ApplyLoanClicked   -> applyLoanClicked()

            is LoanApplicationEvent.ScreenFocused      -> setContent()
        }
    }

    private fun setContent() {
        if (loanRequest == null) {
            viewModelScope.launch {
                _effects.emit(LoanApplicationEffect.ShowMessage(ErrorMessage.NotFound))
            }
            return
        }

        _state.value = LoanApplicationState.Content(loanRequest)
    }

    private fun onFormChanged(update: (LoanRequest) -> LoanRequest) {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        _state.value = LoanApplicationState.Content(update(currentState.loanRequest))
    }

    private fun applyLoanClicked() {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        val currentRequest = currentState.loanRequest

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = LoanApplicationState.Loading

            createLoanRequestUseCase(currentRequest)

            _effects.emit(LoanApplicationEffect.NavigateToLoanRegisteredScreen)

            _state.value = LoanApplicationState.Content(currentRequest)
        }
    }
}