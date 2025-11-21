package com.example.nesterovhomework.feature_menu.di

import com.example.nesterovhomework.feature_menu.ui.fragment.MenuFragment
import dagger.Subcomponent

@Subcomponent(modules = [MenuModule::class])
interface MenuComponent {
    fun inject(fragment: MenuFragment)

    @Subcomponent.Factory
    interface Factory {
        fun create(): MenuComponent
    }
}