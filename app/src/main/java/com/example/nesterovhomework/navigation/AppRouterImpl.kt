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

    override fun navigateToLoanApplication(
        navController: NavController,
        loanRequest: LoanRequest
    ) {
        val bundle = Bundle().apply {
            putLoanRequest(loanRequest)
        }
        navController.navigateWithAnim(R.id.loanApplicationFragment, bundle)
    }

    override fun navigateToLoanDetails(navController: NavController, loanId: Long) {
        val bundle = Bundle().apply {
            putLoanId(loanId)
        }
        navController.navigateWithAnim(R.id.loanDetailsFragment, bundle)
    }

    override fun navigateToLoanHistory(navController: NavController) {
        navController.navigateWithAnim(R.id.loanHistoryFragment)
    }

    override fun navigateToLoanRegistered(navController: NavController) {
        navController.navigateWithClearStack(R.id.loanRegisteredFragment)
    }

    override fun navigateToAuth(navController: NavController) {
        navController.navigateWithClearStack(R.id.authFragment)
    }

    override fun navigateToHelp(navController: NavController) {
        navController.navigateWithClearStack(R.id.helpFragment)
    }

    override fun navigateToServiceUnavailable(navController: NavController) {
        navController.navigateWithClearStack(R.id.serviceUnavailableFragment)
    }

    override fun navigateToLanguage(navController: NavController) {
        navController.navigateWithClearStack(R.id.languageFragment)
    }

    override fun navigateToSpecialOffer(navController: NavController) {
        navController.navigateWithClearStack(R.id.specialOfferFragment)
    }
}

private fun NavController.navigateWithClearStack(
    destinationId: Int,
    bundle: Bundle? = null
) {
    val navOptions = navOptions {
        launchSingleTop = true
        popUpTo(currentDestination!!.id) {
            inclusive = true
        }
        anim {
            enter = R.anim.slide_in_right
            exit = R.anim.slide_out_left
            popEnter = R.anim.slide_in_left
            popExit = R.anim.slide_out_right
        }
    }
    navigate(destinationId, bundle, navOptions)
}

private fun NavController.navigateWithAnim(
    destinationId: Int,
    bundle: Bundle? = null
) {
    val navOptions = navOptions {
        anim {
            enter = R.anim.slide_in_right
            exit = R.anim.slide_out_left
            popEnter = R.anim.slide_in_left
            popExit = R.anim.slide_out_right
        }
    }
    navigate(destinationId, bundle, navOptions)
}
