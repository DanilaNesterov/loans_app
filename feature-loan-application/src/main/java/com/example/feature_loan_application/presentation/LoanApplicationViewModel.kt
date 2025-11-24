package com.example.feature_loan_application.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_ui.model.ErrorMapper
import com.example.core_ui.model.ErrorMessage
import com.example.feature_loan_application.usecase.CreateLoanRequestUseCase
import com.example.feature_loan_application.usecase.ValidateFirstNameUseCase
import com.example.feature_loan_application.usecase.ValidateLastNameUseCase
import com.example.feature_loan_application.usecase.ValidatePhoneNumberUseCase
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
    private val validateFirstNameUseCase: ValidateFirstNameUseCase,
    private val validateLastNameUseCase: ValidateLastNameUseCase,
    private val validatePhoneNumberUseCase: ValidatePhoneNumberUseCase,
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
            is LoanApplicationEvent.FirstNameChanged   -> onFirstNameChanged(event.firstName)

            is LoanApplicationEvent.LastNameChanged    -> onLastNameChanged(event.lastName)

            is LoanApplicationEvent.PhoneNumberChanged -> onPhoneNumberChanged(event.phoneNumber)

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

    private fun onFirstNameChanged(firstName: String) {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        _state.value = currentState.copy(
            loanRequest = currentState.loanRequest.copy(firstName = firstName),
            firstNameError = null
        )
    }

    private fun onLastNameChanged(lastName: String) {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        _state.value = currentState.copy(
            loanRequest = currentState.loanRequest.copy(lastName = lastName),
            lastNameError = null
        )
    }

    private fun onPhoneNumberChanged(phoneNumber: String) {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        _state.value = currentState.copy(
            loanRequest = currentState.loanRequest.copy(phoneNumber = phoneNumber),
            phoneNumberError = null
        )
    }

    private fun applyLoanClicked() {
        val currentState = _state.value
        if (currentState !is LoanApplicationState.Content) return

        val currentRequest = currentState.loanRequest

        val formattedRequest = currentRequest.copy(
            firstName = currentRequest.firstName.replaceFirstChar { it.uppercaseChar() },
            lastName = currentRequest.lastName.replaceFirstChar { it.uppercaseChar() }
        )

        val firstNameResult = validateFirstNameUseCase(currentRequest.firstName)
        val lastNameResult = validateLastNameUseCase(currentRequest.lastName)
        val phoneNumberResult = validatePhoneNumberUseCase(currentRequest.phoneNumber)

        val hasErrors = listOf(
            firstNameResult,
            lastNameResult,
            phoneNumberResult
        ).any { !it.successful }

        _state.value = currentState.copy(
            firstNameError = firstNameResult.errorMessage,
            lastNameError = lastNameResult.errorMessage,
            phoneNumberError = phoneNumberResult.errorMessage
        )

        if (hasErrors) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = LoanApplicationState.Loading

            createLoanRequestUseCase(formattedRequest)

            _effects.emit(LoanApplicationEffect.NavigateToLoanRegisteredScreen)

            _state.value = LoanApplicationState.Content(formattedRequest)
        }
    }
}