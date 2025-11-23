package com.example.core_auth.data.local

import android.content.SharedPreferences
import javax.inject.Inject
import javax.inject.Singleton
import androidx.core.content.edit

interface TokenDataSource {

    fun saveToken(token: String)

    fun getToken(): String?

    fun clearToken()
}

@Singleton
class TokenDataSourceImpl @Inject constructor(
    private val encryptedPrefs: SharedPreferences
) : TokenDataSource {

    companion object {
        private const val TOKEN_KEY = "jwt_token"
    }

    override fun saveToken(token: String) {
        encryptedPrefs.edit { putString(TOKEN_KEY, token) }
    }

    override fun getToken(): String? {
        return encryptedPrefs.getString(TOKEN_KEY, null)
    }

    override fun clearToken() {
        encryptedPrefs.edit { remove(TOKEN_KEY) }
    }
}