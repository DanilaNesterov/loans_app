package com.example.core_ui.compose

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_ui.R
import com.example.core_ui.theme.AppTheme

sealed interface BottomNavBarDestination {
    object Home : BottomNavBarDestination
    object Menu : BottomNavBarDestination
}

@Composable
fun AppBottomNavBar(
    currentRoute: BottomNavBarDestination,
    onHomeClick: () -> Unit,
    onMenuClick: () -> Unit
) {
    NavigationBar(
        containerColor = AppTheme.colors.backgroundPrimary,
        modifier = Modifier.shadow(16.dp)
    ) {
        NavigationBarItem(
            selected = currentRoute == BottomNavBarDestination.Home,
            onClick = onHomeClick,
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_home),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.bottom_nav_item_home),
                    style = MaterialTheme.typography.labelSmall,
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AppTheme.colors.primary,
                selectedTextColor = AppTheme.colors.primary,
                unselectedIconColor = AppTheme.colors.iconSecondary,
                unselectedTextColor = AppTheme.colors.fontSecondary,
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = currentRoute == BottomNavBarDestination.Menu,
            onClick = onMenuClick,
            icon = {
                Icon(
                    painter = painterResource(R.drawable.ic_menu),
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
            },
            label = {
                Text(
                    text = stringResource(R.string.bottom_nav_item_menu),
                    style = MaterialTheme.typography.labelSmall
                )
            },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = AppTheme.colors.primary,
                selectedTextColor = AppTheme.colors.primary,
                unselectedIconColor = AppTheme.colors.iconSecondary,
                unselectedTextColor = AppTheme.colors.fontSecondary,
                indicatorColor = Color.Transparent
            )
        )
    }
}