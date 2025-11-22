package com.example.nesterovhomework.app.di

import android.content.Context
import com.example.nesterovhomework.app.MainActivity
import com.example.nesterovhomework.core_navigation.AppRouter
import com.example.nesterovhomework.feature_auth.di.AuthComponent
import com.example.nesterovhomework.feature_home.di.HomeComponent
import com.example.nesterovhomework.feature_loan_application.di.LoanApplicationComponent
import com.example.nesterovhomework.feature_loan_details.di.LoanDetailsComponent
import com.example.nesterovhomework.feature_loan_history.di.LoanHistoryComponent
import com.example.nesterovhomework.feature_menu.di.MenuComponent
import com.example.nesterovhomework.feature_onboarding.di.OnboardingComponent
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