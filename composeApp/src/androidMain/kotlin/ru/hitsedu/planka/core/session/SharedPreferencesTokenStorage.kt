package ru.hitsedu.planka.core.session

import android.content.Context
import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.session.SessionTokenStorage

internal class SharedPreferencesTokenStorage(context: Context) : SessionTokenStorage {
    private val preferences = context.getSharedPreferences("planka.auth", Context.MODE_PRIVATE)

    override fun load(): AuthTokenPair? {
        val accessToken = preferences.getString(ACCESS_TOKEN_KEY, null)
        val refreshToken = preferences.getString(REFRESH_TOKEN_KEY, null)
        return if (accessToken != null && refreshToken != null) {
            AuthTokenPair(accessToken = accessToken, refreshToken = refreshToken)
        } else {
            null
        }
    }

    override fun save(tokens: AuthTokenPair) {
        preferences.edit()
            .putString(ACCESS_TOKEN_KEY, tokens.accessToken)
            .putString(REFRESH_TOKEN_KEY, tokens.refreshToken)
            .apply()
    }

    override fun clear() {
        preferences.edit()
            .remove(ACCESS_TOKEN_KEY)
            .remove(REFRESH_TOKEN_KEY)
            .apply()
    }

    private companion object {
        const val ACCESS_TOKEN_KEY = "planka.accessToken"
        const val REFRESH_TOKEN_KEY = "planka.refreshToken"
    }
}
