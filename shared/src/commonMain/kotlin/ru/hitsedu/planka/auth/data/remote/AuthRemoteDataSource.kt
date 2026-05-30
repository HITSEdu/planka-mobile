package ru.hitsedu.planka.auth.data.remote

import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.auth.domain.model.UserProfile

interface AuthRemoteDataSource {
    suspend fun register(email: String, password: String, name: String?): AuthTokenPair
    suspend fun login(email: String, password: String): AuthTokenPair
    suspend fun refresh(refreshToken: String): AuthTokenPair
    suspend fun logout(accessToken: String, refreshToken: String)
    suspend fun me(accessToken: String): UserProfile
}
