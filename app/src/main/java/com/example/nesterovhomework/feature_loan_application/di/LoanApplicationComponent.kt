package com.example.nesterovhomework.feature_loan_application.di

import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.feature_loan_application.ui.LoanApplicationFragment
import dagger.BindsInstance
import dagger.Subcomponent

@Subcomponent(modules = [LoanApplicationModule::class])
interface LoanApplicationComponent {
    fun inject(fragment: LoanApplicationFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(@BindsInstance loanRequest: LoanRequest?): LoanApplicationComponent
    }
}