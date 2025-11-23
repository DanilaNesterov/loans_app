package com.example.feature_loan_details.di

import com.example.core_di.LoanId
import com.example.feature_loan_details.ui.fragment.LoanDetailsFragment
import dagger.BindsInstance
import dagger.Subcomponent

@Subcomponent(modules = [LoanDetailsModule::class])
interface LoanDetailsComponent {
    fun inject(fragment: LoanDetailsFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance @LoanId id: Long?): LoanDetailsComponent
    }
}