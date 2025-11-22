package com.example.nesterovhomework.app

import android.app.Application
import android.content.Context
import com.example.nesterovhomework.app.di.AppComponent
import com.example.nesterovhomework.app.di.DaggerAppComponent
import com.example.nesterovhomework.core_loans.domain.model.LoanRequest
import com.example.nesterovhomework.core_navigation.AppRouter
import com.example.nesterovhomework.core_navigation.AppRouterProvider
import com.example.nesterovhomework.feature_auth.di.AuthComponent
import com.example.nesterovhomework.feature_auth.di.AuthComponentProvider
import com.example.nesterovhomework.feature_home.di.HomeComponent
import com.example.nesterovhomework.feature_home.di.HomeComponentProvider
import com.example.nesterovhomework.feature_loan_application.di.LoanApplicationComponent
import com.example.nesterovhomework.feature_loan_application.di.LoanApplicationComponentProvider
import com.example.nesterovhomework.feature_loan_details.di.LoanDetailsComponent
import com.example.nesterovhomework.feature_loan_details.di.LoanDetailsComponentProvider
import com.example.nesterovhomework.feature_loan_history.di.LoanHistoryComponent
import com.example.nesterovhomework.feature_loan_history.di.LoanHistoryComponentProvider
import com.example.nesterovhomework.feature_menu.di.MenuComponent
import com.example.nesterovhomework.feature_menu.di.MenuComponentProvider
import com.example.nesterovhomework.feature_onboarding.di.OnboardingComponent
import com.example.nesterovhomework.feature_onboarding.di.OnboardingComponentProvider

class App :
    Application(),
    AuthComponentProvider,
    OnboardingComponentProvider,
    HomeComponentProvider,
    LoanApplicationComponentProvider,
    LoanHistoryComponentProvider,
    LoanDetailsComponentProvider,
    MenuComponentProvider,
    AppRouterProvider {

    private var _appComponent: AppComponent? = null
    val appComponent: AppComponent
        get() = checkNotNull(_appComponent) {
            error("appComponent is not initialized")

        }

    override fun onCreate() {
        super.onCreate()
        _appComponent = DaggerAppComponent.builder()
            .context(this)
            .build()
    }

    override fun provideAuthComponent(): AuthComponent =
        appComponent.getAuthComponent().create()

    override fun provideOnboardingComponent(): OnboardingComponent =
        appComponent.getOnboardingComponent().create()

    override fun provideHomeComponent(): HomeComponent =
        appComponent.getHomeComponent().create()

    override fun provideLoanApplicationComponent(loanRequest: LoanRequest?): LoanApplicationComponent =
        appComponent.getLoanApplicationComponent().create(loanRequest)

    override fun provideLoanHistoryComponent(): LoanHistoryComponent =
        appComponent.getLoanHistoryComponent().create()

    override fun provideLoanDetailsComponent(id: Long?): LoanDetailsComponent =
        appComponent.getLoanDetailsComponent().create(id)

    override fun provideMenuComponent(): MenuComponent =
        appComponent.getMenuComponent().create()

    override fun appRouter(): AppRouter = appComponent.appRouter()

}

val Context.appComponent: AppComponent
    get() = when (this) {
        is App -> appComponent
        else   -> (applicationContext as App).appComponent
    }