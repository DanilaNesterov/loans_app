package com.example.feature_auth.di

import com.example.feature_auth.ui.fragment.AuthFragment
import dagger.Subcomponent

@Subcomponent(modules = [AuthPresentationModule::class])
interface AuthComponent {
    fun inject(fragment: AuthFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): AuthComponent
    }
}