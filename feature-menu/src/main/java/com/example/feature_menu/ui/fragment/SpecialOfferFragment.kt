package com.example.feature_menu.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.core_navigation.AppRouter
import com.example.core_navigation.AppRouterProvider
import com.example.core_ui.theme.NesterovHomeworkTheme
import com.example.feature_menu.ui.compose.SpecialOfferScreen

class SpecialOfferFragment : Fragment() {

    private val router: AppRouter by lazy {
        (requireActivity().application as AppRouterProvider).appRouter()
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
                    SpecialOfferScreen(
                        navigateToMenu = {
                            router.navigateToMenu(navController)
                        },
                        navigateToBankBranch = {
                            router.navigateToServiceUnavailable(navController)
                        },
                    )
                }
            }
        }
    }
}