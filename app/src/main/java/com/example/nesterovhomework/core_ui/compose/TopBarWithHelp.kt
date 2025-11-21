package com.example.nesterovhomework.core_ui.compose

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarWithHelp(
    title: String,
    onHelpClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary
            )
        },
        actions = {
            IconButton(onClick = onHelpClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_help),
                    tint = AppTheme.colors.iconSecondary,
                    contentDescription = "Помощь"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = AppTheme.colors.backgroundPrimary
        ),
        modifier = modifier
    )
}