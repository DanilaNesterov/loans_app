package com.example.nesterovhomework.feature_loan_details.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.core_di.LoanId
import com.example.nesterovhomework.core_ui.model.ErrorMapper
import com.example.nesterovhomework.core_loans.data.mapper.LoanUiMapper
import com.example.nesterovhomework.core_ui.model.ErrorMessage
import com.example.nesterovhomework.feature_loan_details.usecase.GetLoanByIdUseCase
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanDetailsViewModel @Inject constructor(
    private val getLoanByIdUseCase: GetLoanByIdUseCase,
    private val loanUiMapper: LoanUiMapper,
    private val errorMapper: ErrorMapper,
    @LoanId val loanId: Long?
) : ViewModel() {

    private val _state = MutableStateFlow<LoanDetailsState>(LoanDetailsState.Initial)
    val state = _state.asStateFlow()

    private val _effects = MutableSharedFlow<LoanDetailsEffect>()
    val effects = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            _effects.emit(LoanDetailsEffect.ShowMessage(error))
        }
    }

    fun onEvent(event: LoanDetailsEvent) {
        when (event) {
            LoanDetailsEvent.ScreenFocused -> loadLoanDetails()
        }
    }

    private fun loadLoanDetails() {

        if (loanId == null) {
            viewModelScope.launch {
                _effects.emit(LoanDetailsEffect.ShowMessage(ErrorMessage.NotFound))
            }
            return
        }

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {

            _state.value = LoanDetailsState.Loading

            val loan = loanUiMapper.toUi(getLoanByIdUseCase(loanId))

            _state.value = LoanDetailsState.Content(loan)
        }
    }
}