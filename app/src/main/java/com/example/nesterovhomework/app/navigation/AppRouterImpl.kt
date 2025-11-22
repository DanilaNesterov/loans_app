package com.example.nesterovhomework.app.navigation

import android.os.Bundle
import androidx.navigation.NavController
import androidx.navigation.navOptions
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_navigation.AppRouter
import com.example.nesterovhomework.core_navigation.putLoanId
import com.example.nesterovhomework.core_navigation.putLoanRequest

class AppRouterImpl: AppRouter {

    override fun navigateToHome(navController: NavController) {
        navController.popBackStack(R.id.loanRegisteredFragment, true)
        navController.popBackStack(R.id.loanApplicationFragment, true)
        navController.popBackStack(R.id.authFragment, true)

        val navOptions = navOptions {
            launchSingleTop = true
        }
        navController.navigate(R.id.homeFragment, null, navOptions)
    }

    override fun navigateToOnboarding(navController: NavController) {
        navController.navigate(R.id.onboardingFragment)
    }

    override fun navigateToMenu(navController: NavController) {
        navController.popBackStack(R.id.loanRegisteredFragment, true)
        navController.popBackStack(R.id.loanApplicationFragment, true)
        navController.popBackStack(R.id.authFragment, true)

        val navOptions = navOptions {
            launchSingleTop = true
        }
        navController.navigate(R.id.menuFragment, null, navOptions)
    }

    override fun navigateToLoanApplication(
        navController: NavController,
        loanRequest: LoanRequest
    ) {
        val bundle = Bundle().apply {
            putLoanRequest(loanRequest)
        }

        navController.popBackStack(R.id.loanRegisteredFragment, true)
        navController.popBackStack(R.id.loanApplicationFragment, true)

        val navOptions = navOptions {
            popUpTo(R.id.homeFragment) { inclusive = false }
            launchSingleTop = true
        }

        navController.navigate(R.id.loanApplicationFragment, bundle, navOptions)
    }

    override fun navigateToLoanDetails(
        navController: NavController,
        loanId: Long
    ) {
        val bundle = Bundle().apply {
            putLoanId(loanId)
        }
        navController.navigate(R.id.loanDetailsFragment, bundle)
    }

    override fun navigateToLoanHistory(navController: NavController) {
        navController.navigate(R.id.loanHistoryFragment)
    }

    override fun navigateToLoanRegistered(navController: NavController) {
        navController.popBackStack(R.id.loanApplicationFragment, true)
        navController.popBackStack(R.id.loanRegisteredFragment, true)

        val navOptions = navOptions {
            popUpTo(R.id.homeFragment) { inclusive = false }
            launchSingleTop = true
        }
        navController.navigate(R.id.loanRegisteredFragment, null, navOptions)
    }

    override fun navigateToAuth(navController: NavController) {
        navController.popBackStack(navController.graph.startDestinationId, true)

        val navOptions = navOptions {
            launchSingleTop = true
        }
        navController.navigate(R.id.authFragment, null, navOptions)
    }
}