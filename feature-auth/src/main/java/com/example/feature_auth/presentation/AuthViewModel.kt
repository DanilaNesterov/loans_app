package com.example.feature_auth.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core_auth.domain.Auth
import com.example.core_ui.model.ErrorMapper
import com.example.feature_auth.usecase.CheckAuthUseCase
import com.example.feature_auth.usecase.LoginUseCase
import com.example.feature_auth.usecase.RegisterUseCase
import com.example.feature_auth.usecase.ValidateConfirmPasswordUseCase
import com.example.feature_auth.usecase.ValidatePasswordUseCase
import com.example.feature_auth.usecase.ValidateUsernameUseCase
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
    private val validateUsernameUseCase: ValidateUsernameUseCase,
    private val validatePasswordUseCase: ValidatePasswordUseCase,
    private val validateConfirmPasswordUseCase: ValidateConfirmPasswordUseCase,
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

            is AuthEvent.UsernameChanged           -> onUsernameChanged(event.username)

            is AuthEvent.PasswordChanged           -> onPasswordChanged(event.password)

            is AuthEvent.ConfirmPasswordChanged    -> onConfirmPasswordChanged(event.confirmPassword)

            is AuthEvent.PasswordVisibilityChanged -> onPasswordVisibilityChanged(event.isVisible)

            is AuthEvent.ModeChanged               -> onModeChanged(event.mode)

            is AuthEvent.LoginClicked              -> onLoginClicked()

            is AuthEvent.RegisterClicked           -> onRegisteredClicked()

            is AuthEvent.ScreenFocused             -> checkAuthorization()
        }
    }

    private fun onUsernameChanged(username: String) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = currentState.copy(
            username = username,
            usernameError = null
        )
    }

    private fun onPasswordChanged(password: String) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = currentState.copy(
            password = password,
            passwordError = null
        )
    }

    private fun onConfirmPasswordChanged(confirmPassword: String) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = currentState.copy(
            confirmPassword = confirmPassword,
            confirmPasswordError = null
        )
    }

    private fun onPasswordVisibilityChanged(isVisible: Boolean) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = currentState.copy(passwordVisible = isVisible)
    }

    private fun onModeChanged(mode: AuthMode) {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        _state.value = currentState.copy(
            mode = mode,
            username = "",
            password = "",
            confirmPassword = "",
            usernameError = null,
            passwordError = null,
            confirmPasswordError = null
        )
    }

    private fun onRegisteredClicked() {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        val usernameResult = validateUsernameUseCase(currentState.username)
        val passwordResult = validatePasswordUseCase(currentState.password)
        val confirmPasswordResult = validateConfirmPasswordUseCase(
            password = currentState.password,
            confirmPassword = currentState.confirmPassword
        )

        val hasError = listOf(
            usernameResult,
            passwordResult,
            confirmPasswordResult
        ).any { !it.successful }

        _state.value = currentState.copy(
            usernameError = usernameResult.errorMessage,
            passwordError = passwordResult.errorMessage,
            confirmPasswordError = confirmPasswordResult.errorMessage
        )

        if (hasError) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = currentState.copy(isSubmitting = true)
            registerUseCase(Auth(currentState.username, currentState.password))
            _state.value = currentState.copy(isSubmitting = false)
            _effects.emit(AuthEffect.NavigateToOnboarding)
        }
    }

    private fun onLoginClicked() {
        val currentState = _state.value
        if (currentState !is AuthState.Content) return

        val usernameResult = validateUsernameUseCase(currentState.username)
        val passwordResult = validatePasswordUseCase(currentState.password)

        val hasError = listOf(
            usernameResult,
            passwordResult,
        ).any { !it.successful }

        _state.value = currentState.copy(
            usernameError = usernameResult.errorMessage,
            passwordError = passwordResult.errorMessage,
        )

        if (hasError) return

        viewModelScope.launch(coroutineExceptionHandler + Dispatchers.IO) {
            _state.value = currentState.copy(isSubmitting = true)
            loginUseCase(Auth(currentState.username, currentState.password))
            _state.value = currentState.copy(isSubmitting = false)
            _effects.emit(AuthEffect.NavigateToHome)
        }
    }
}