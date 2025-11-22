package com.example.nesterovhomework.feature_onboarding.ui.fragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_navigation.AppRouter
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_onboarding.di.OnboardingComponentProvider
import com.example.nesterovhomework.feature_onboarding.presentation.OnboardingViewModel
import com.example.nesterovhomework.feature_onboarding.ui.compose.OnboardingScreen
import javax.inject.Inject

class OnboardingFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    @Inject
    lateinit var router: AppRouter

    private val viewModel: OnboardingViewModel by viewModels { factory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as OnboardingComponentProvider)
            .provideOnboardingComponent()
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
                    OnboardingScreen(
                        viewModel = viewModel,
                        onNavigateToHome = {
                            router.navigateToHome(findNavController())
                        }
                    )
                }
            }
        }
    }
}