package com.example.nesterovhomework.feature_loan_details.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_loan_details.presentation.LoanDetailsViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface LoanDetailsModule {

    @Binds
    @IntoMap
    @ViewModelKey(LoanDetailsViewModel::class)
    fun bindLoanDetailsViewModel(viewModel: LoanDetailsViewModel): ViewModel
}