package com.example.nesterovhomework.feature_home.recent_loans.di

import com.example.nesterovhomework.feature_home.ui.fragment.HomeFragment
import dagger.Subcomponent

@Subcomponent(modules = [RecentLoansModule::class])
interface RecentLoansComponent {
    fun inject(fragment: HomeFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): RecentLoansComponent
    }
}