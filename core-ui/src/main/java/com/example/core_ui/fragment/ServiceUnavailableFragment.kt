package com.example.core_ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.core_navigation.AppRouter
import com.example.core_navigation.AppRouterProvider
import com.example.core_ui.compose.ServiceUnavailableScreen
import com.example.core_ui.theme.NesterovHomeworkTheme

class ServiceUnavailableFragment : Fragment() {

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
                    ServiceUnavailableScreen(
                        navigateToHome = {
                            router.navigateToHome(navController)
                        }
                    )
                }
            }
        }
    }
}