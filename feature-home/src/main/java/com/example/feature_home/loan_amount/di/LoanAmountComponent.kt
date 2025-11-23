package com.example.feature_home.loan_amount.di

import com.example.feature_home.ui.fragment.HomeFragment
import dagger.Subcomponent

@Subcomponent(modules = [LoanAmountModule::class])
interface LoanAmountComponent {
    fun inject(fragment: HomeFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): LoanAmountComponent
    }
}