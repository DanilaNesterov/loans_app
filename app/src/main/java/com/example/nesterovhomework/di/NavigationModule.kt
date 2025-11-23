package com.example.nesterovhomework.di

import com.example.core_navigation.AppRouter
import com.example.nesterovhomework.navigation.AppRouterImpl
import dagger.Module
import dagger.Provides

@Module
class NavigationModule {

    @Provides
    fun provideStudentRouter(): AppRouter = AppRouterImpl()
}