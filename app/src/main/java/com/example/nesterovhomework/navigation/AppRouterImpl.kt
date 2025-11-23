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
        val navOptions = navOptions {
            launchSingleTop = true
            popUpTo(navController.graph.startDestinationId) { inclusive = true }
        }
        navController.navigate(R.id.homeFragment, null, navOptions)
    }

    override fun navigateToMenu(navController: NavController) {
        val navOptions = navOptions {
            launchSingleTop = true
            popUpTo(navController.graph.startDestinationId) { inclusive = true }
        }
        navController.navigate(R.id.menuFragment, null, navOptions)
    }

    override fun navigateToOnboarding(navController: NavController) {
        navController.navigate(R.id.onboardingFragment)
    }

    override fun navigateToLoanApplication(navController: NavController, loanRequest: LoanRequest) {
        val bundle = Bundle().apply { putLoanRequest(loanRequest) }
        val navOptions = navOptions {
            launchSingleTop = true
            popUpTo(R.id.homeFragment) { inclusive = false }
        }
        navController.navigate(R.id.loanApplicationFragment, bundle, navOptions)
    }

    override fun navigateToLoanDetails(navController: NavController, loanId: Long) {
        val bundle = Bundle().apply { putLoanId(loanId) }
        navController.navigate(R.id.loanDetailsFragment, bundle)
    }

    override fun navigateToLoanHistory(navController: NavController) {
        navController.navigate(R.id.loanHistoryFragment)
    }

    override fun navigateToLoanRegistered(navController: NavController) {
        val navOptions = navOptions {
            launchSingleTop = true
            popUpTo(R.id.homeFragment) { inclusive = false }
        }
        navController.navigate(R.id.loanRegisteredFragment, null, navOptions)
    }

    override fun navigateToAuth(navController: NavController) {
        val navOptions = navOptions {
            launchSingleTop = true
            popUpTo(navController.graph.startDestinationId) { inclusive = true }
        }
        navController.navigate(R.id.authFragment, null, navOptions)
    }
}