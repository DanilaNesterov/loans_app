package com.example.nesterovhomework.app.di

import com.example.nesterovhomework.app.navigation.AppRouterImpl
import com.example.nesterovhomework.core_navigation.AppRouter
import dagger.Module
import dagger.Provides

@Module
class NavigationModule {

    @Provides
    fun provideStudentRouter(): AppRouter = AppRouterImpl()
}