package com.example.feature_menu.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_ui.compose.AppButton
import com.example.core_ui.compose.TopBarWithBack
import com.example.core_ui.theme.AppTheme
import com.example.feature_menu.R

@Composable
fun LanguageScreen(
    navigateToMenu: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopBarWithBack(
                title = stringResource(R.string.language_screen_top_bar),
                onBackClick = navigateToMenu
            )
        },
        bottomBar = {
            AppButton(
                text = stringResource(R.string.language_screen_apply_button_text),
                onClick = { },
            )
        },
        containerColor = AppTheme.colors.backgroundPrimary,
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(color = AppTheme.colors.backgroundPrimary)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
            ) {
                Text(
                    text = stringResource(R.string.radio_button_text_russian),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppTheme.colors.fontPrimary,
                )
                RadioButton(
                    selected = true,
                    onClick = { },
                    colors = RadioButtonDefaults.colors(
                        selectedColor = AppTheme.colors.primary
                    )
                )
            }
        }
    }
}