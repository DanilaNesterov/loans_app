package com.example.feature_home.loan_amount.di

import androidx.lifecycle.ViewModel
import com.example.core_di.ViewModelKey
import com.example.feature_home.loan_amount.presentation.LoanAmountViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface LoanAmountModule {

    @Binds
    @IntoMap
    @ViewModelKey(LoanAmountViewModel::class)
    fun bindLoanAmountViewModel(viewModel: LoanAmountViewModel): ViewModel
}