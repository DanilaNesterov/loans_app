package com.example.feauture_onboarding.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feauture_onboarding.data.OnboardingPageProvider
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

class OnboardingViewModel @Inject constructor(
    private val pagesProvider: OnboardingPageProvider
) : ViewModel() {
    
    private val pages = pagesProvider.getPages()
    
    private val _state = MutableStateFlow(OnboardingState(
        pages = pages,
    ))
    val state: StateFlow<OnboardingState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<OnboardingEffect>()
    val effects: SharedFlow<OnboardingEffect> = _effects.asSharedFlow()

    fun onEvent(event: OnboardingEvent) {
        when (event) {
            is OnboardingEvent.NextClicked     -> onNextPageClicked()
            is OnboardingEvent.BackClicked     -> onPreviousPageClicked()
            is OnboardingEvent.CompleteClicked -> onOnboardingCompleted()
            is OnboardingEvent.OnPageChanged   -> onPageChanged(event.page)
        }
    }

    private fun onNextPageClicked() {
        val currentPage = _state.value.currentPage
        if (currentPage < _state.value.pages.size - 1) {
            _state.update { it.copy(currentPage = currentPage + 1) }
        } else {
            onOnboardingCompleted()
        }
    }

    private fun onPreviousPageClicked() {
        val currentPage = _state.value.currentPage
        if (_state.value.currentPage > 0) {
            _state.update { it.copy(currentPage = currentPage - 1) }
        }
    }

    private fun onPageChanged(page: Int) {
        if (page in 0 until _state.value.pages.size) {
            _state.update { it.copy(currentPage = page) }
        }
    }

    private fun onOnboardingCompleted() {
        viewModelScope.launch {
            _state.update { it.copy(isComplete = true) }
            _effects.emit(OnboardingEffect.NavigateToHome)
        }
    }
}