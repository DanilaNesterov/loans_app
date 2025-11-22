package com.example.nesterovhomework.feature_loan_application.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.nesterovhomework.R
import com.example.nesterovhomework.core_navigation.AppRouter
import com.example.nesterovhomework.core_navigation.AppRouterProvider
import com.example.nesterovhomework.databinding.FragmentLoanRegisteredBinding

class LoanRegisteredFragment : Fragment() {

    private val router: AppRouter by lazy {
        (requireActivity().application as AppRouterProvider).appRouter()
    }

    private var _binding: FragmentLoanRegisteredBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoanRegisteredBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.topBar.navigationIcon =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_close)

        val navController = findNavController()

        binding.topBar.setNavigationOnClickListener {
            router.navigateToHome(navController)
        }

        binding.bottomButton.setOnClickListener {
            router.navigateToHome(navController)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}