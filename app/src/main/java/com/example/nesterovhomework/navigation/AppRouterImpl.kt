package com.example.nesterovhomework.navigation

import android.os.Bundle
import androidx.navigation.NavController
import androidx.navigation.navOptions
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_navigation.AppRouter
import com.example.core_navigation.putLoanId
import com.example.core_navigation.putLoanRequest
import com.example.nesterovhomework.R

class AppRouterImpl : AppRouter {

    override fun navigateToHome(navController: NavController) {
        navController.navigateWithClearStack(R.id.homeFragment)
    }

    override fun navigateToMenu(navController: NavController) {
        navController.navigateWithClearStack(R.id.menuFragment)
    }

    override fun navigateToOnboarding(navController: NavController) {
        navController.navigateWithClearStack(R.id.onboardingFragment)
    }

    override fun navigateToLoanApplication(navController: NavController, loanRequest: LoanRequest) {
        val bundle = Bundle().apply {
            putLoanRequest(loanRequest)
        }
        navController.navigate(R.id.loanApplicationFragment, bundle)
    }

    override fun navigateToLoanDetails(navController: NavController, loanId: Long) {
        val bundle = Bundle().apply {
            putLoanId(loanId)
        }
        navController.navigate(R.id.loanDetailsFragment, bundle)
    }

    override fun navigateToLoanHistory(navController: NavController) {
        navController.navigate(R.id.loanHistoryFragment)
    }

    override fun navigateToLoanRegistered(navController: NavController) {
        navController.navigateWithClearStack(R.id.loanRegisteredFragment)
    }

    override fun navigateToAuth(navController: NavController) {
        navController.navigateWithClearStack(R.id.authFragment)
    }
}

private fun NavController.navigateWithClearStack(destinationId: Int) {
    val navOptions = navOptions {
        launchSingleTop = true
        popUpTo(currentDestination!!.id) {
            inclusive = true
        }
    }
    navigate(destinationId, null, navOptions)
}