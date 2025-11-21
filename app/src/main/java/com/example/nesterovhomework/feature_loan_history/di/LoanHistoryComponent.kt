package com.example.nesterovhomework.feature_loan_history.di

import com.example.nesterovhomework.feature_loan_history.ui.fragment.LoanHistoryFragment
import dagger.Subcomponent

@Subcomponent(modules = [LoanHistoryModule::class])
interface LoanHistoryComponent {
    fun inject(fragment: LoanHistoryFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): LoanHistoryComponent
    }
}