package com.example.nesterovhomework.core_navigation

import androidx.navigation.NavController
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest

interface AppRouter {

    fun navigateToHome(navController: NavController)

    fun navigateToOnboarding(navController: NavController)

    fun navigateToMenu(navController: NavController)

    fun navigateToLoanApplication(navController: NavController, loanRequest: LoanRequest)

    fun navigateToLoanDetails(navController: NavController, loanId: Long)

    fun navigateToLoanHistory(navController: NavController)

    fun navigateToLoanRegistered(navController: NavController)

    fun navigateToAuth(navController: NavController)
}