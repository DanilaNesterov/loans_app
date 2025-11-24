package com.example.feature_menu.ui.fragment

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
import com.example.core_di.ViewModelFactory
import com.example.core_navigation.AppRouter
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_menu.di.MenuComponentProvider
import com.example.feature_menu.presentation.MenuViewModel
import com.example.feature_menu.ui.compose.MenuScreen
import javax.inject.Inject

class MenuFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    @Inject
    lateinit var router: AppRouter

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
                            router.navigateToLoanHistory(navController)
                        },
                        onNavigateToSpecialOffer = {
                            router.navigateToSpecialOffer(navController)
                        },
                        onNavigateToBankBranch = {
                            router.navigateToServiceUnavailable(navController)
                        },
                        onNavigateToHelp = {
                            router.navigateToHelp(navController)
                        },
                        onNavigateToLanguage = {
                            router.navigateToLanguage(navController)
                        },
                        onNavigateToAuth = {
                            router.navigateToAuth(navController)
                        },
                        onNavigateToOnboarding = {
                            router.navigateToOnboarding(navController)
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
}