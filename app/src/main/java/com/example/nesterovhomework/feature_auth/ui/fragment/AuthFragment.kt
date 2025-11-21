package com.example.nesterovhomework.feature_auth.ui.fragment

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
import androidx.navigation.navOptions
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_di.ViewModelFactory
import com.example.nesterovhomework.core_ui.theme.NesterovHomeworkTheme
import com.example.nesterovhomework.feature_auth.di.AuthComponentProvider
import com.example.nesterovhomework.feature_auth.presentation.AuthEvent
import com.example.nesterovhomework.feature_auth.presentation.AuthViewModel
import com.example.nesterovhomework.feature_auth.ui.compose.AuthScreen
import kotlinx.coroutines.launch
import javax.inject.Inject

class AuthFragment : Fragment() {

    @Inject
    lateinit var factory: ViewModelFactory

    private val viewModel: AuthViewModel by viewModels { factory }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        (context.applicationContext as AuthComponentProvider)
            .provideAuthComponent()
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
                val options = navOptions {
                    popUpTo(R.id.authFragment) { inclusive = true }
                    launchSingleTop = true
                }
                NesterovHomeworkTheme {
                    AuthScreen(
                        viewModel = viewModel,
                        onNavigateToHome = {
                            val action = AuthFragmentDirections.Companion.actionAuthFragmentToHomeFragment()
                            navController.navigate(action.actionId, null, options)
                        },
                        onNavigateToOnboarding = {
                            val action = AuthFragmentDirections.Companion.actionAuthFragmentToOnboardingFragment()
                            navController.navigate(action.actionId, null, options)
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
                viewModel.onEvent(AuthEvent.ScreenFocused)
            }
        }
    }
}