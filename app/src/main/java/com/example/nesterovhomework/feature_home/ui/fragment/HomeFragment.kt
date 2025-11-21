package com.example.nesterovhomework.feature_home.ui.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_home.di.HomeComponentProvider
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanAmountViewModel
import com.example.nesterovhomework.feature_home.loan_amount.presentation.LoanConditionsEvent
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansEvent
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansViewModel
import com.example.nesterovhomework.feature_home.ui.compose.HomeScreen
import kotlinx.coroutines.launch
import javax.inject.Inject

class HomeFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    private val loanAmountViewModel: LoanAmountViewModel by viewModels { factory }

    private val recentLoansViewModel: RecentLoansViewModel by viewModels { factory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as HomeComponentProvider)
            .provideHomeComponent()
            .inject(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                NesterovHomeworkTheme {

                    val navController = findNavController()

                    HomeScreen(
                        loanAmountViewModel = loanAmountViewModel,
                        recentLoansViewModel = recentLoansViewModel,
                        onNavigateToOnboarding = {
                            val action =
                                HomeFragmentDirections.actionHomeFragmentToOnboardingFragment()
                            navController.navigate(action)
                        },
                        onNavigateToCreateLoan = { loanRequest ->
                            val action =
                                HomeFragmentDirections.actionHomeFragmentToLoanApplicationFragment(
                                    loanRequest = loanRequest
                                )
                            navController.navigate(action)
                        },
                        onNavigateToLoanHistory = {
                            val action =
                                HomeFragmentDirections.actionHomeFragmentToLoanHistoryFragment()
                            navController.navigate(action)
                        },
                        onNavigateToLoanDetails = { id ->
                            val action =
                                HomeFragmentDirections.actionHomeFragmentToLoanDetailsFragment(id)
                            navController.navigate(action)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                loanAmountViewModel.onEvent(LoanConditionsEvent.ScreenFocused)
                recentLoansViewModel.onEvent(RecentLoansEvent.ScreenFocused)
            }
        }
    }
}