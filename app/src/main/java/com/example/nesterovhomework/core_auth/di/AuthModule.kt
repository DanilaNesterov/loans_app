package com.example.nesterovhomework.core_auth.di

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKeys
import com.example.nesterovhomework.core_auth.data.local.TokenDataSource
import com.example.nesterovhomework.core_auth.data.local.TokenDataSourceImpl
import com.example.nesterovhomework.core_auth.data.remote.api.AuthApiService
import com.example.nesterovhomework.core_auth.data.remote.datasource.AuthRemoteDataSource
import com.example.nesterovhomework.core_auth.data.remote.datasource.AuthRemoteDataSourceImpl
import com.example.nesterovhomework.core_auth.data.repository.AuthRepositoryImpl
import com.example.nesterovhomework.core_auth.domain.AuthRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import javax.inject.Singleton


@Module
abstract class AuthModule {

    @Binds
    @Singleton
    abstract fun bindsAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAuthRemoteDataSource(
        authRemoteDataSourceImpl: AuthRemoteDataSourceImpl
    ): AuthRemoteDataSource

    companion object {
        private const val SECURE_PREFS = "secure_prefs"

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
        ): TokenDataSource = TokenDataSourceImpl(prefs)

        @Provides
        @Singleton
        fun provideAuthApiService(retrofit: Retrofit): AuthApiService =
            retrofit.create(AuthApiService::class.java)
    }
}