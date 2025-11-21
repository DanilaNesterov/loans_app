package com.example.nesterovhomework.core_ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nesterovhomework.core_ui.theme.AppTheme

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = modifier.background(color = AppTheme.colors.backgroundPrimary)
    ) {

        CircularProgressIndicator(
            strokeWidth = 4.dp,
            color = AppTheme.colors.primary,
            modifier = Modifier.size(48.dp)
        )
    }
}