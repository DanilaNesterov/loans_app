package com.example.nesterovhomework.feature_home.recent_loans.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_home.recent_loans.presentation.RecentLoansViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface RecentLoansModule {

    @Binds
    @IntoMap
    @ViewModelKey(RecentLoansViewModel::class)
    fun bindRecentLoansViewModel(viewModel: RecentLoansViewModel): ViewModel

}