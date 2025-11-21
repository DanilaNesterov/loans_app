package com.example.nesterovhomework.feature_auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nesterovhomework.core_auth.entity.Auth
import com.example.nesterovhomework.core_loans.mapper.ErrorMapper
import com.example.nesterovhomework.feature_auth.usecase.CheckAuthUseCase
import com.example.nesterovhomework.feature_auth.usecase.LoginUseCase
import com.example.nesterovhomework.feature_auth.usecase.RegisterUseCase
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

class AuthViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val registerUseCase: RegisterUseCase,
    private val checkAuthUseCase: CheckAuthUseCase,
    private val errorMapper: ErrorMapper
) : ViewModel() {

    private val _state = MutableStateFlow<AuthState>(AuthState.Initial)
    val state: StateFlow<AuthState> = _state.asStateFlow()

    private val _effects = MutableSharedFlow<AuthEffect>(replay = 1)
    val effects: SharedFlow<AuthEffect> = _effects.asSharedFlow()

    private val coroutineExceptionHandler = CoroutineExceptionHandler { _, throwable ->
        val error = errorMapper.throwableToErrorMessage(throwable)
        viewModelScope.launch {
            val current = _state.value
            if (current is AuthState.Content) {
                _state.value = current.copy(isSubmitting = false)
            }
            _effects.emit(AuthEffect.ShowMessage(error))
        }
    }

    private fun checkAuthorization() {
        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = AuthState.Loading

            val isAuthorized = checkAuthUseCase()

            _state.value = AuthState.Content(
                mode = AuthMode.LOGIN,
                username = "",
                password = "",
                confirmPassword = "",
                passwordVisible = false,
                isSubmitting = false,
                isAuthenticated = isAuthorized
            )

            if (isAuthorized) {
                _effects.emit(AuthEffect.NavigateToHome)
            }
        }
    }

    fun onEvent(event: AuthEvent) {
        when (event) {
            is AuthEvent.UsernameChanged           -> onFormChanged { it.copy(username = event.username) }

            is AuthEvent.PasswordChanged           -> onFormChanged { it.copy(password = event.password) }

            is AuthEvent.ConfirmPasswordChanged    -> onFormChanged { it.copy(confirmPassword = event.confirmPassword) }

            is AuthEvent.PasswordVisibilityChanged -> onFormChanged { it.copy(passwordVisible = event.visible) }

            is AuthEvent.ModeChanged               -> onModeChanged(event.mode)

            is AuthEvent.LoginClicked              -> onLoginClicked()

            is AuthEvent.RegisterClicked           -> onRegisteredClicked()

            is AuthEvent.ScreenFocused             -> checkAuthorization()
        }
    }

    private fun onFormChanged(update: (AuthState.Content) -> AuthState.Content) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = update(currentState)
    }

    private fun onModeChanged(mode: AuthMode) {
        val current = _state.value
        if (current !is AuthState.Content) return

        _state.value = current.copy(
            mode = mode,
            username = "",
            password = "",
            confirmPassword = ""
        )
    }

    private fun onRegisteredClicked() {
        val current = _state.value
        if (current !is AuthState.Content) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = current.copy(isSubmitting = true)
            registerUseCase(Auth(current.username, current.password))
            _state.value = current.copy(isSubmitting = false)
            _effects.emit(AuthEffect.NavigateToOnboarding)
        }
    }

    private fun onLoginClicked() {
        val current = _state.value
        if (current !is AuthState.Content) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = current.copy(isSubmitting = true)
            loginUseCase(Auth(current.username, current.password))
            _state.value = current.copy(isSubmitting = false)
            _effects.emit(AuthEffect.NavigateToHome)
        }
    }
}