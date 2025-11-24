package com.example.feature_loan_application.ui.fragment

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
import com.example.core_di.ViewModelFactory
import com.example.core_loans.domain.model.LoanRequest
import com.example.core_navigation.AppRouter
import com.example.core_navigation.getLoanRequest
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_loan_application.di.LoanApplicationComponentProvider
import com.example.feature_loan_application.presentation.LoanApplicationEvent
import com.example.feature_loan_application.presentation.LoanApplicationViewModel
import com.example.feature_loan_application.ui.compose.LoanApplicationScreen
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanApplicationFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    @Inject
    lateinit var router: AppRouter

    private val viewModel: LoanApplicationViewModel by viewModels { factory }

    private val loanRequest: LoanRequest? by lazy {
        arguments.getLoanRequest()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as LoanApplicationComponentProvider)
            .provideLoanApplicationComponent(loanRequest)
            .inject(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val navController = findNavController()
        return ComposeView(requireContext()).apply {
            setContent {
                NesterovHomeworkTheme {
                    LoanApplicationScreen(
                        viewModel = viewModel,
                        onNavigateToBack = {
                            navController.navigateUp()
                        },
                        onNavigateToLoanRegistered = {
                            router.navigateToLoanRegistered(navController)
                        },
                        onNavigateToMenu = {
                            router.navigateToMenu(navController)

                        },
                        onNavigateToHome = {
                            router.navigateToHome(navController)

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
                viewModel.onEvent(LoanApplicationEvent.ScreenFocused)
            }
        }
    }
}