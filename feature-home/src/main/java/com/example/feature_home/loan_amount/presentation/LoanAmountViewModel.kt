package com.example.feature_home.loan_amount.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.model.ErrorMapper
import com.example.feature_home.usecase.GetLoanConditionsUseCase
import com.example.feature_home.usecase.ValidateLoanAmountUseCase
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
    private val validateLoanAmountUseCase: ValidateLoanAmountUseCase,
    private val errorMapper: ErrorMapper
) : ViewModel() {

    private val _state = MutableStateFlow<LoanAmountState>(LoanAmountState.Initial)
    val state: StateFlow<LoanAmountState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<LoanAmountEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(LoanAmountEffect.ShowMessage(error))
            _state.value = LoanAmountState.Error
        }
    }

    fun onEvent(event: LoanAmountEvent) {

        when (event) {
            is LoanAmountEvent.AmountChanged -> onAmountChanged(event.amount)

            is LoanAmountEvent.ContinueClicked -> onContinueClicked()

            is LoanAmountEvent.EditClicked -> onEditClicked()

            is LoanAmountEvent.EditAmountChanged -> onEditAmountChanged(event.value)

            is LoanAmountEvent.EditDone -> onEditDone()

            is LoanAmountEvent.ScreenFocused -> getLoanConditions()

            is LoanAmountEvent.RetryClicked -> getLoanConditions()
        }
    }

    private fun onEditClicked() {
        val currentState = _state.value
        if (currentState !is LoanAmountState.Content) return

        _state.value = currentState.copy(
            isEditing = true,
            amountError = null,
        )
    }

    private fun onEditAmountChanged(amount: String) {
        val currentState = _state.value
        if (currentState !is LoanAmountState.Content) return

        val amountInput = amount.filter { it.isDigit() }.take(6)

        val newAmount = amountInput.toLongOrNull() ?: currentState.amount

        _state.value = currentState.copy(
            amountInput = amountInput,
            amount = newAmount,
            amountError = null
        )
    }

    private fun onEditDone() {
        val currentState = _state.value
        if (currentState !is LoanAmountState.Content) return

        val correctAmount = if (currentState.amountInput.isBlank()) {
            DEFAULT_AMOUNT
        } else {
            currentState.amount
        }

        _state.value = currentState.copy(
            amount = correctAmount,
            amountInput = correctAmount.toString(),
            isEditing = false,
            amountError = null
        )
    }

    private fun onAmountChanged(amount: Float) {
        val currentState = _state.value
        if (currentState !is LoanAmountState.Content) return

        val amountLong = amount.toLong()

        _state.value = currentState.copy(
            amount = amountLong,
            amountInput = amountLong.toString()
        )
    }

    private fun onContinueClicked() {
        val currentState = _state.value
        if (currentState !is LoanAmountState.Content) return

        val loanResult = validateLoanAmountUseCase(
            amount = currentState.amount,
            maxAmount = currentState.loanConditions.maxAmount
        )

        val hasError = !loanResult.successful

        _state.value = currentState.copy(
            isEditing = false,
            amountError = loanResult.errorMessage
        )

        if (hasError) return

        val loanRequest = LoanRequest(
            firstName = "",
            lastName = "",
            phoneNumber = "",
            amount = currentState.amount,
            percent = currentState.loanConditions.percent,
            period = currentState.loanConditions.period
        )

        viewModelScope.launch(coroutineExceptionHandler) {
            _effects.emit(LoanAmountEffect.NavigateToCreateLoan(loanRequest))
        }
    }

    private fun getLoanConditions() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = LoanAmountState.Loading
            val loanConditions = getLoanConditionsUseCase()
            _state.value = LoanAmountState.Content(
                loanConditions = loanConditions
            )
        }
    }

    private companion object {
        private const val DEFAULT_AMOUNT = 1000L
    }
}
