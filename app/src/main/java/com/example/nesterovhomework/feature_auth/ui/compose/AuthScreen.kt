package com.example.nesterovhomework.feature_auth.ui.compose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_ui.theme.AppTheme
import com.example.nesterovhomework.feature_auth.presentation.AuthEvent
import com.example.nesterovhomework.feature_auth.presentation.AuthState
import com.example.nesterovhomework.feature_auth.presentation.AuthViewModel

@Composable
fun AuthScreen(
    viewModel: AuthViewModel,
    onNavigateToHome: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
    modifier: Modifier = Modifier
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        modifier = modifier,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = AppTheme.colors.fontPrimary)
        ) {
            AuthLogoContent(
                state = state,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 256.dp)
            )

            AuthFormContent(
                state = state,
                onEvent = viewModel::onEvent,
                modifier = Modifier.align(Alignment.BottomCenter)
            )

            AuthBehavior(
                snackbarHostState = snackbarHostState,
                effects = viewModel.effects,
                onNavigateToHome = onNavigateToHome,
                onNavigateToOnboarding = onNavigateToOnboarding,
            )
        }
    }
}

@Composable
private fun AuthLogoContent(
    state: AuthState,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Image(
            painter = painterResource(R.drawable.logo_night),
            contentDescription = "Логотип",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .height(100.dp)
                .fillMaxWidth()
                .padding(horizontal = 44.dp)
        )

        Spacer(Modifier.height(24.dp))

        when (state) {
            is AuthState.Content,
            is AuthState.Initial -> Unit

            is AuthState.Loading -> {
                CircularProgressIndicator(
                    color = AppTheme.colors.primary,
                    strokeWidth = 4.dp,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun AuthFormContent(
    state: AuthState,
    onEvent: (AuthEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (val current = state) {
        is AuthState.Content -> {
            if (!current.isAuthenticated) {
                Surface(
                    color = AppTheme.colors.backgroundPrimary,
                    shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
                    modifier = modifier.fillMaxWidth()
                ) {
                    AuthForm(
                        state = current,
                        onEvent = onEvent
                    )
                }

            }
        }
        is AuthState.Initial,
        is AuthState.Loading -> Unit
    }
}