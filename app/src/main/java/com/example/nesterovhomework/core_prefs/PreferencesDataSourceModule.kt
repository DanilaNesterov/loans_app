package com.example.nesterovhomework.core_prefs

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.example.nesterovhomework.core_auth.datasource.TokenDataSource
import com.example.nesterovhomework.core_auth.datasource.TokenDataSourceImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class PreferencesDataSourceModule {

    companion object {
        private const val SECURE_PREFS = "secure_prefs"
    }

    @Provides
    @Singleton
    fun provideEncryptedPrefs(context: Context): SharedPreferences =
        EncryptedSharedPreferences.create(
            SECURE_PREFS,
            MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC),
            context,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )

    @Provides
    fun providePrefsDataSource(
        prefs: SharedPreferences
    ): TokenDataSource =
        TokenDataSourceImpl(prefs)
}