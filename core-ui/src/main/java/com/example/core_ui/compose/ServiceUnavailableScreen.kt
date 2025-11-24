package com.example.core_ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.core_ui.R
import com.example.core_ui.theme.AppTheme

@Composable
fun ServiceUnavailableScreen(
    navigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopBarWithClose(
                onCloseClick = navigateToHome
            )
        },
        bottomBar = {
            AppButton(
                text = stringResource(R.string.button_text_back_to_home),
                onClick = navigateToHome,
            )
        },
        containerColor = AppTheme.colors.backgroundPrimary,
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .background(color = AppTheme.colors.backgroundPrimary)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxSize()
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_sorry),
                    contentDescription = null,
                    tint = Color.Unspecified
                )

                Text(
                    text = stringResource(R.string.service_unavailable_screen_text),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.headlineMedium,
                    color = AppTheme.colors.fontPrimary
                )
            }
        }
    }
}
