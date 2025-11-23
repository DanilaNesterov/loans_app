package com.example.nesterovhomework.di

import android.content.Context
import com.example.core_navigation.AppRouter
import com.example.feature_auth.di.AuthComponent
import com.example.feature_home.di.HomeComponent
import com.example.feature_loan_application.di.LoanApplicationComponent
import com.example.feature_loan_details.di.LoanDetailsComponent
import com.example.feature_loan_history.di.LoanHistoryComponent
import com.example.feature_menu.di.MenuComponent
import com.example.feauture_onboarding.di.OnboardingComponent
import com.example.nesterovhomework.MainActivity
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AppModule::class])
interface AppComponent {

    fun inject(target: MainActivity)

    fun appRouter(): AppRouter

    fun getAuthComponent(): AuthComponent.Factory
    fun getOnboardingComponent(): OnboardingComponent.Factory
    fun getHomeComponent(): HomeComponent.Factory
    fun getLoanApplicationComponent(): LoanApplicationComponent.Factory
    fun getLoanHistoryComponent(): LoanHistoryComponent.Factory
    fun getLoanDetailsComponent(): LoanDetailsComponent.Factory
    fun getMenuComponent(): MenuComponent.Factory

    @Component.Builder
    interface Builder {
        @BindsInstance
        fun context(appContext: Context): Builder
        fun build(): AppComponent
    }
}