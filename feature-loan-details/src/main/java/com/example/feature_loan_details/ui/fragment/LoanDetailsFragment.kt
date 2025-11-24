package com.example.feature_loan_details.ui.fragment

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
import com.example.core_navigation.getLoanId
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_loan_details.di.LoanDetailsComponentProvider
import com.example.feature_loan_details.presentation.LoanDetailsEvent
import com.example.feature_loan_details.presentation.LoanDetailsViewModel
import com.example.feature_loan_details.ui.compose.LoanDetailsScreen
import kotlinx.coroutines.launch
import javax.inject.Inject

class LoanDetailsFragment : Fragment() {

    @Inject
    lateinit var router: AppRouter

    @Inject
    lateinit var factory: ViewModelFactory

    private val viewModel: LoanDetailsViewModel by viewModels { factory }

    private val loanId: Long? by lazy {
        arguments.getLoanId()
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as LoanDetailsComponentProvider)
            .provideLoanDetailsComponent(loanId)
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
                    LoanDetailsScreen(
                        viewModel = viewModel,
                        onNavigateBack = { navController.navigateUp() },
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
                viewModel.onEvent(LoanDetailsEvent.ScreenFocused)
            }
        }
    }
}