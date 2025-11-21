package com.example.nesterovhomework.feature_loan_details.ui.fragment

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
import androidx.navigation.fragment.navArgs
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_loan_details.ui.compose.LoanDetailsScreen
import com.example.nesterovhomework.feature_loan_details.di.LoanDetailsComponentProvider
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsEvent
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.getValue

class LoanDetailsFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    private val viewModel: LoanDetailsViewModel by viewModels { factory }

    private val args: LoanDetailsFragmentArgs by navArgs()

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as LoanDetailsComponentProvider)
            .provideLoanDetailsComponent(args.loanId)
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
                        onNavigateBack = {
                            navController.navigateUp()
                        },
                        modifier = Modifier.Companion.fillMaxSize()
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