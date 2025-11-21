package com.example.nesterovhomework.feature_menu.ui.fragment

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
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_menu.presentation.MenuViewModel
import com.example.nesterovhomework.feature_menu.di.MenuComponentProvider
import com.example.nesterovhomework.feature_menu.ui.compose.MenuScreen
import javax.inject.Inject

class MenuFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    private val viewModel: MenuViewModel by viewModels { factory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as MenuComponentProvider)
            .provideMenuComponent()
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
                    MenuScreen(
                        viewModel = viewModel,
                        onNavigateToLoanHistory = {
                            val action =
                                MenuFragmentDirections.actionMenuFragmentToLoanHistoryFragment()
                            navController.navigate(action)
                        },
                        onNavigateToSpecialOffer = { },
                        onNavigateToBankBranch = { },
                        onNavigateToHelp = { },
                        onNavigateToLanguage = { },
                        onNavigateToAuth = {
                            val action = MenuFragmentDirections.actionMenuFragmentToAuthFragment()
                            navController.navigate(action)
                        },
                        onNavigateToOnboarding = {
                            val action =
                                MenuFragmentDirections.actionMenuFragmentToOnboardingFragment()
                            navController.navigate(action)
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}