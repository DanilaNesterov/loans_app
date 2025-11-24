package com.example.feature_menu.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import com.example.core_ui.compose.AppButton
import com.example.core_ui.compose.TopBarWithClose
import com.example.core_ui.theme.AppTheme
import com.example.feature_menu.R

@Composable
fun SpecialOfferScreen(
    navigateToMenu: () -> Unit,
    navigateToBankBranch: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopBarWithClose(
                onCloseClick = navigateToMenu
            )
        },
        bottomBar = {
            AppButton(
                text = stringResource(R.string.special_offer_screen_buttton_text),
                onClick = navigateToBankBranch,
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
                    painter = painterResource(R.drawable.ic_approve_money),
                    tint = Color.Unspecified,
                    contentDescription = null,
                )

                Text(
                    text = stringResource(R.string.special_offer_screen_title),
                    style = MaterialTheme.typography.headlineMedium,
                    textAlign = TextAlign.Center,
                    color = AppTheme.colors.fontPrimary
                )

                Text(
                    text = stringResource(R.string.special_offer_screen_text),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppTheme.colors.fontPrimary
                )
            }
        }
    }
}