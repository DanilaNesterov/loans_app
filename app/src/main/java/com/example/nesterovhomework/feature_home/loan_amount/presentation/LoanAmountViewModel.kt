package com.example.nesterovhomework.feature_home.loan_amount.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_ui.model.ErrorMapper
import com.example.nesterovhomework.feature_home.usecase.GetLoanConditionsUseCase
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanAmountViewModel @Inject constructor(
    private val getLoanConditionsUseCase: GetLoanConditionsUseCase,
    private val errorMapper: ErrorMapper
) : ViewModel() {

    private val _state = MutableStateFlow<LoanConditionsState>(LoanConditionsState.Initial)
    val state: StateFlow<LoanConditionsState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<LoanConditionsEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(LoanConditionsEffect.ShowMessage(error))
        }
    }

    fun onEvent(event: LoanConditionsEvent) {

        when (event) {
            is LoanConditionsEvent.AmountChanged     -> onAmountChanged(event.amount)

            is LoanConditionsEvent.ContinueClicked   -> onContinueClicked()

            is LoanConditionsEvent.EditClicked       -> onEditClicked()

            is LoanConditionsEvent.EditAmountChanged -> onEditAmountChanged(event.value)

            is LoanConditionsEvent.EditDone          -> onEditDone()

            is LoanConditionsEvent.ScreenFocused     -> getLoanConditions()
        }
    }

    private fun onEditClicked() {
        val currentState = _state.value
        if (currentState !is LoanConditionsState.Content) return

        _state.value = currentState.copy(
            isEditing = true,
            editAmount = currentState.amount.toInt().toString()
        )
    }

    private fun onEditAmountChanged(value: String) {
        val currentState = _state.value
        if (currentState !is LoanConditionsState.Content) return

        _state.value = currentState.copy(editAmount = value)
    }

    private fun onEditDone() {
        val currentState = _state.value
        if (currentState !is LoanConditionsState.Content) return

        val maxAmount = currentState.loanConditions.maxAmount
        val editAmount = currentState.editAmount.toFloatOrNull() ?: 0f

        val amount = editAmount
            .coerceAtLeast(0f)
            .coerceAtMost(maxAmount.toFloat())

        _state.value = currentState.copy(
            isEditing = false,
            amount = amount,
            editAmount = amount.toInt().toString()
        )
    }

    private fun onAmountChanged(amount: Float) {
        val currentState = _state.value
        if (currentState !is LoanConditionsState.Content) return

        _state.value = currentState.copy(amount = amount)
    }

    private fun onContinueClicked() {
        val currentState = _state.value
        if (currentState !is LoanConditionsState.Content) return

        val loanRequest = LoanRequest(
            firstName = "",
            lastName = "",
            phoneNumber = "",
            amount = currentState.amount.toLong(),
            percent = currentState.loanConditions.percent,
            period = currentState.loanConditions.period
        )
        viewModelScope.launch(coroutineExceptionHandler) {
            _effects.emit(LoanConditionsEffect.NavigateToCreateLoan(loanRequest))
        }
    }

    private fun getLoanConditions() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = LoanConditionsState.Loading
            val loanConditions = getLoanConditionsUseCase()
            _state.value = LoanConditionsState.Content(
                amount = 1000f,
                loanConditions = loanConditions
            )
        }
    }
}
