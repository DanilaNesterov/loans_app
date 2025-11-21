package com.example.nesterovhomework.feature_menu.presentation

sealed interface MenuEvent {

    data object LoanHistoryClicked : MenuEvent

    data object SpecialOfferClicked : MenuEvent

    data object BankBranchClicked : MenuEvent

    data object HelpClicked : MenuEvent

    data object LanguageClicked : MenuEvent

    data object LogoutClicked: MenuEvent

    data object LogoutCancelClicked: MenuEvent

    data object LogoutConfirmClicked: MenuEvent
}