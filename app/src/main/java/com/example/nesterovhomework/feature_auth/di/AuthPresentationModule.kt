package com.example.nesterovhomework.feature_auth.di

import androidx.lifecycle.ViewModel
import com.example.nesterovhomework.core_di.ViewModelKey
import com.example.nesterovhomework.feature_auth.presentation.AuthViewModel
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