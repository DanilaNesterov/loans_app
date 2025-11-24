package com.example.feature_auth.ui.compose

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core_ui.model.UiText
import com.example.core_ui.theme.AppTheme
import com.example.feature_auth.R
import com.example.feature_auth.presentation.AuthEvent
import com.example.feature_auth.presentation.AuthMode
import com.example.feature_auth.presentation.AuthState

@Composable
fun AuthForm(
    state: AuthState.Content,
    onEvent: (AuthEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        AuthModeTabs(
            mode = state.mode,
            onModeChange = { onEvent(AuthEvent.ModeChanged(it)) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (state.mode) {
            AuthMode.LOGIN -> LoginForm(
                username = state.username,
                password = state.password,
                passwordVisible = state.passwordVisible,
                onUsernameChanged = { onEvent(AuthEvent.UsernameChanged(it)) },
                onPasswordChanged = { onEvent(AuthEvent.PasswordChanged(it)) },
                onPasswordVisibilityChange = { onEvent(AuthEvent.PasswordVisibilityChanged(it)) },
                onLoginClick = { onEvent(AuthEvent.LoginClicked) },
                usernameError = state.usernameError,
                passwordError = state.passwordError,
                submitIsEnabled = !state.isSubmitting
            )

            AuthMode.REGISTER -> RegisterForm(
                username = state.username,
                password = state.password,
                confirmPassword = state.confirmPassword,
                passwordVisible = state.passwordVisible,
                onUsernameChanged = { onEvent(AuthEvent.UsernameChanged(it)) },
                onPasswordChanged = { onEvent(AuthEvent.PasswordChanged(it)) },
                onConfirmPasswordChanged = { onEvent(AuthEvent.ConfirmPasswordChanged(it)) },
                onPasswordVisibilityChange = { onEvent(AuthEvent.PasswordVisibilityChanged(it)) },
                onRegisterClick = { onEvent(AuthEvent.RegisterClicked) },
                submitIsEnabled = !state.isSubmitting,
                usernameError = state.usernameError,
                passwordError = state.passwordError,
                confirmPasswordError = state.confirmPasswordError
            )
        }
    }
}

@Composable
private fun AuthModeTabs(
    mode: AuthMode,
    onModeChange: (AuthMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier.fillMaxWidth()
    ) {
        AuthModeTabItem(
            text = stringResource(R.string.auth_mode_login_tab_text),
            selected = mode == AuthMode.LOGIN,
            onClick = { onModeChange(AuthMode.LOGIN) },
            modifier = Modifier.weight(1f)
        )

        VerticalDivider(
            modifier = Modifier
                .height(24.dp)
                .width(1.dp)
        )

        AuthModeTabItem(
            text = stringResource(R.string.auth_mode_register_tab_text),
            selected = mode == AuthMode.REGISTER,
            onClick = { onModeChange(AuthMode.REGISTER) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun AuthModeTabItem(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        textAlign = TextAlign.Center,
        color = if (selected) {
            AppTheme.colors.primaryDark
        } else {
            AppTheme.colors.fontSecondary
        },
        modifier = modifier
            .clickable(
                onClick = onClick,
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
    )
}

@Composable
private fun LoginForm(
    username: String,
    password: String,
    passwordVisible: Boolean,
    usernameError: UiText?,
    passwordError: UiText?,
    submitIsEnabled: Boolean,
    onUsernameChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onPasswordVisibilityChange: (Boolean) -> Unit,
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
    ) {
        LoginField(
            value = username,
            onValueChange = onUsernameChanged,
            errorText = usernameError
        )

        Spacer(Modifier.height(12.dp))

        PasswordField(
            value = password,
            onValueChange = onPasswordChanged,
            visible = passwordVisible,
            onVisibilityChange = onPasswordVisibilityChange,
            label = stringResource(R.string.confirm_password_text_field_label),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            errorText = passwordError
        )

        Spacer(Modifier.height(12.dp))

        SubmitButton(
            text = stringResource(R.string.login_form_submit_button_text),
            onClick = onLoginClick,
            isEnabled = submitIsEnabled
        )
    }
}

@Composable
private fun RegisterForm(
    username: String,
    password: String,
    confirmPassword: String,
    passwordVisible: Boolean,
    submitIsEnabled: Boolean,
    usernameError: UiText?,
    passwordError: UiText?,
    confirmPasswordError: UiText?,
    onUsernameChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onPasswordVisibilityChange: (Boolean) -> Unit,
    onRegisterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp)
    ) {
        LoginField(
            value = username,
            onValueChange = onUsernameChanged,
            errorText = usernameError
        )

        Spacer(Modifier.height(12.dp))

        PasswordField(
            value = password,
            onValueChange = onPasswordChanged,
            visible = passwordVisible,
            onVisibilityChange = onPasswordVisibilityChange,
            label = stringResource(R.string.password_text_field_label),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Next
            ),
            errorText = passwordError
        )

        Spacer(Modifier.height(12.dp))

        PasswordField(
            value = confirmPassword,
            onValueChange = onConfirmPasswordChanged,
            visible = passwordVisible,
            onVisibilityChange = onPasswordVisibilityChange,
            label = stringResource(R.string.confirm_password_text_field_label),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            errorText = confirmPasswordError
        )

        Spacer(Modifier.height(12.dp))

        SubmitButton(
            text = stringResource(R.string.register_form_submit_button_text),
            isEnabled = submitIsEnabled,
            onClick = onRegisterClick,
        )
    }
}

@Composable
private fun LoginField(
    value: String,
    errorText: UiText?,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        shape = MaterialTheme.shapes.medium,
        label = {
            Text(
                text = stringResource(R.string.username_text_field_label),
                style = MaterialTheme.typography.bodyMedium,
                color = AppTheme.colors.fontPrimary
            )
        },
        supportingText = {
            if (errorText != null) {
                Text(
                    text = errorText.asString(),
                    color = AppTheme.colors.error,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        },
        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Password,
            imeAction = ImeAction.Next
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AppTheme.colors.borderPrimary,
            cursorColor = AppTheme.colors.fontPrimary,
            selectionColors = TextSelectionColors(
                handleColor = AppTheme.colors.fontPrimary,
                backgroundColor = AppTheme.colors.fontPrimary,
            )
        ),
        modifier = modifier.fillMaxWidth(),
        singleLine = true,
    )
}

@Composable
private fun SubmitButton(
    text: String,
    isEnabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        shape = MaterialTheme.shapes.medium,
        enabled = isEnabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = AppTheme.colors.primary
        ),
        modifier = modifier.fillMaxWidth(),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = AppTheme.colors.fontPrimary
        )
    }
}

@Composable
private fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    visible: Boolean,
    onVisibilityChange: (Boolean) -> Unit,
    keyboardOptions: KeyboardOptions,
    label: String,
    errorText: UiText?,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        supportingText = {
            if (errorText != null) {
                Text(
                    text = errorText.asString(),
                    color = AppTheme.colors.error,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        },
        shape = MaterialTheme.shapes.medium,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium,
                color = AppTheme.colors.fontPrimary
            )
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = AppTheme.colors.borderPrimary,
            cursorColor = AppTheme.colors.fontPrimary,
            selectionColors = TextSelectionColors(
                handleColor = AppTheme.colors.fontPrimary,
                backgroundColor = AppTheme.colors.fontPrimary,
            )
        ),
        singleLine = true,
        visualTransformation = if (visible) {
            VisualTransformation.None
        } else {
            PasswordVisualTransformation()
        },
        keyboardOptions = keyboardOptions,
        trailingIcon = {
            val image = if (visible) {
                Icons.Filled.Visibility
            } else {
                Icons.Filled.VisibilityOff
            }
            IconButton(onClick = { onVisibilityChange(!visible) }) {
                Icon(
                    imageVector = image,
                    contentDescription = null
                )
            }
        },
        modifier = modifier.fillMaxWidth(),
    )
}