package com.example.feature_auth.di

import androidx.lifecycle.ViewModel
import com.example.core_di.ViewModelKey
import com.example.feature_auth.presentation.AuthViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface AuthPresentationModule {

    @Binds
    @IntoMap
    @ViewModelKey(AuthViewModel::class)
    fun bindAuthViewModel(viewModel: AuthViewModel): ViewModel
}