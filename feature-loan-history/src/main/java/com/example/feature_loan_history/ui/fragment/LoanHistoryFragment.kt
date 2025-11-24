package com.example.feature_loan_history.ui.fragment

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
import com.example.core_navigation.AppRouter
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_loan_history.di.LoanHistoryComponentProvider
import com.example.feature_loan_history.presentation.LoanHistoryEvent
import com.example.feature_loan_history.presentation.LoanHistoryViewModel
import com.example.feature_loan_history.ui.compose.LoanHistoryScreen
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanHistoryFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    @Inject
    lateinit var router: AppRouter

    private val viewModel: LoanHistoryViewModel by viewModels { factory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as LoanHistoryComponentProvider)
            .provideLoanHistoryComponent()
            .inject(this)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val navController = findNavController()
                NesterovHomeworkTheme {
                    LoanHistoryScreen(
                        viewModel = viewModel,
                        onNavigateToBack = { navController.navigateUp() },
                        onNavigateToLoanDetails = { id ->
                            router.navigateToLoanDetails(navController, id)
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
                viewModel.onEvent(LoanHistoryEvent.ScreenFocused)
            }
        }
    }
}