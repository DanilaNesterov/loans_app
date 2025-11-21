package com.example.nesterovhomework.feature_loan_application.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_loan_application.presentation.LoanApplicationViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface LoanApplicationModule {

    @Binds
    @IntoMap
    @ViewModelKey(LoanApplicationViewModel::class)
    fun bindLoanApplicationViewModel(viewModel: LoanApplicationViewModel): ViewModel
}