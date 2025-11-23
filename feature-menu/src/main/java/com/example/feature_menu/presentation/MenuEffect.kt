package com.example.feature_menu.presentation

import com.example.core_ui.model.ErrorMessage

sealed interface MenuEffect {

    data object NavigateToLoanHistory : MenuEffect

    data object NavigateToBankBranch : MenuEffect

    data object NavigateToHelp : MenuEffect

    data object NavigateToLanguage : MenuEffect

    data object NavigateToAuth : MenuEffect

    data object NavigateToSpecialOffer : MenuEffect

    data class ShowMessage(val message: ErrorMessage) : MenuEffect
}