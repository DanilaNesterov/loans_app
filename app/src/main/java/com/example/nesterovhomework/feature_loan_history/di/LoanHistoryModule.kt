package com.example.nesterovhomework.feature_loan_history.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_loan_history.presentation.LoanHistoryViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface LoanHistoryModule {

    @Binds
    @IntoMap
    @ViewModelKey(LoanHistoryViewModel::class)
    fun bindLoanHistoryViewModel(viewModel: LoanHistoryViewModel): ViewModel
}