package com.example.nesterovhomework.feature_home.di

import com.example.nesterovhomework.feature_home.loan_amount.di.LoanAmountModule
import com.example.nesterovhomework.feature_home.recent_loans.di.RecentLoansModule
import com.example.nesterovhomework.feature_home.ui.fragment.HomeFragment
import dagger.Subcomponent

@Subcomponent(modules = [
    LoanAmountModule::class,
    RecentLoansModule::class
])
interface HomeComponent {
    fun inject(fragment: HomeFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): HomeComponent
    }
}