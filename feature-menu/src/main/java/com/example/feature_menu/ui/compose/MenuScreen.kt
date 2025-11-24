package com.example.feature_menu.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.core_ui.compose.AppBottomNavBar
import com.example.core_ui.compose.BottomNavBarDestination
import com.example.core_ui.compose.TopBarWithHelp
import com.example.core_ui.theme.AppTheme
import com.example.feature_menu.R
import com.example.feature_menu.presentation.MenuEvent
import com.example.feature_menu.presentation.MenuState
import com.example.feature_menu.presentation.MenuViewModel


@Composable
fun MenuScreen(
    viewModel: MenuViewModel,
    onNavigateToLoanHistory: () -> Unit,
    onNavigateToSpecialOffer: () -> Unit,
    onNavigateToBankBranch: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToLanguage: () -> Unit,
    onNavigateToAuth: () -> Unit,
    onNavigateToOnboarding: () -> Unit,
    onNavigateToHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopBarWithHelp(
                title = stringResource(
                    R.string.menu_screen_top_bar_title
                ),
                onHelpClick = onNavigateToOnboarding,
            )
        },
        bottomBar = {
            AppBottomNavBar(
                currentRoute = BottomNavBarDestination.Menu,
                onHomeClick = { onNavigateToHome() },
                onMenuClick = { }
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .background(color = AppTheme.colors.backgroundPrimary)
        ) {
            MenuContent(
                state = state,
                onEvent = viewModel::onEvent,
                modifier = Modifier.fillMaxSize()
            )

            MenuBehavior(
                effects = viewModel.effects,
                onNavigateToLoanHistory = onNavigateToLoanHistory,
                onNavigateToSpecialOffer = onNavigateToSpecialOffer,
                onNavigateToBankBranch = onNavigateToBankBranch,
                onNavigateToHelp = onNavigateToHelp,
                onNavigateToLanguage = onNavigateToLanguage,
                onNavigateToAuth = onNavigateToAuth,
                snackbarHostState = snackbarHostState,
            )
        }
    }
}

@Composable
private fun MenuContent(
    state: MenuState,
    onEvent: (MenuEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        MenuItem(
            text = stringResource(R.string.menu_item_loan_history),
            onMenuItemClick = { onEvent(MenuEvent.LoanHistoryClicked) }
        )

        MenuItem(
            text = stringResource(R.string.menu_item_special_offer),
            onMenuItemClick = { onEvent(MenuEvent.SpecialOfferClicked) }
        )

        MenuItem(
            text = stringResource(R.string.menu_item_bank_branch),
            onMenuItemClick = { onEvent(MenuEvent.BankBranchClicked) }
        )

        MenuItem(
            text = stringResource(R.string.menu_item_help),
            onMenuItemClick = { onEvent(MenuEvent.HelpClicked) }
        )

        MenuItem(
            text = stringResource(R.string.menu_item_language),
            onMenuItemClick = { onEvent(MenuEvent.LanguageClicked) }
        )

        MenuItem(
            text = stringResource(R.string.menu_item_logout),
            onMenuItemClick = { onEvent(MenuEvent.LogoutClicked) }
        )

        if (state.isLogoutDialogVisible) {
            LogoutAlertDialog(onEvent = onEvent)
        }
    }
}

@Composable
private fun LogoutAlertDialog(
    onEvent: (MenuEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    AlertDialog(
        onDismissRequest = { onEvent(MenuEvent.LogoutCancelClicked) },
        title = {
            Text(
                text = stringResource(R.string.logout_dialog_title),
                style = MaterialTheme.typography.headlineMedium,
                color = AppTheme.colors.fontPrimary
            )
        },
        confirmButton = {
            TextButton(onClick = { onEvent(MenuEvent.LogoutConfirmClicked) }) {
                Text(
                    text = stringResource(R.string.logout_dialog_confirm_button_text
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppTheme.colors.primaryDark
                )
            }
        },
        dismissButton = {
            TextButton(onClick = { onEvent(MenuEvent.LogoutCancelClicked) }) {
                Text(
                    text = stringResource(R.string.logout_dialog_dismiss_button_text),
                    style = MaterialTheme.typography.bodyMedium,
                    color = AppTheme.colors.primaryDark
                )
            }
        },
        shape = MaterialTheme.shapes.large,
        containerColor = AppTheme.colors.backgroundSecondary,
        modifier = modifier
    )
}

@Composable
private fun MenuItem(
    text: String,
    onMenuItemClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier
            .clickable(onClick = onMenuItemClick)
            .padding(horizontal = 12.dp, vertical = 16.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = AppTheme.colors.fontPrimary
        )

        Icon(
            painter = painterResource(com.example.core_ui.R.drawable.ic_arrow),
            contentDescription = null
        )
    }
}