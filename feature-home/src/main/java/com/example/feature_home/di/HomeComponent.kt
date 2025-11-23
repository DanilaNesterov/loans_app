package com.example.feature_home.di

import com.example.feature_home.loan_amount.di.LoanAmountModule
import com.example.feature_home.recent_loans.di.RecentLoansModule
import com.example.feature_home.ui.fragment.HomeFragment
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