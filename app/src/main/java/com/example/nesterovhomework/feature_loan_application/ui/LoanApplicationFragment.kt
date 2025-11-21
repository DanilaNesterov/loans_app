package com.example.nesterovhomework.feature_loan_application.ui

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
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.navigation.navOptions
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_loan_application.di.LoanApplicationComponentProvider
import com.example.nesterovhomework.feature_loan_application.presentation.LoanApplicationViewModel
import javax.inject.Inject

class LoanApplicationFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    private val viewModel: LoanApplicationViewModel by viewModels { factory }

    private val args: LoanApplicationFragmentArgs by navArgs()

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as LoanApplicationComponentProvider)
            .provideLoanApplicationComponent(args.loanRequest)
            .inject(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val navController = findNavController()

        val options = navOptions {
            popUpTo(R.id.loanApplicationFragment) { inclusive = true }
            launchSingleTop = true
        }

        return ComposeView(requireContext()).apply {
            setContent {
                NesterovHomeworkTheme {
                    LoanApplicationScreen(
                        viewModel = viewModel,
                        onNavigateToBack = {
                            navController.navigateUp()
                        },
                        onNavigateToLoanRegistered = {
                            val action = LoanApplicationFragmentDirections
                                .actionLoanApplicationFragmentToLoanRegisteredFragment()
                            navController.navigate(action.actionId, null, options)
                        },
                        modifier = Modifier.Companion.fillMaxSize()
                    )
                }
            }
        }
    }
}