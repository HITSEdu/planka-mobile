package ru.hitsedu.planka.auth.data.repository

import ru.hitsedu.planka.auth.data.remote.AuthRemoteDataSource
import ru.hitsedu.planka.auth.domain.repository.AuthRepository

class DefaultAuthRepository(
    private val remoteDataSource: AuthRemoteDataSource,
) : AuthRepository {
    override suspend fun register(email: String, password: String, name: String?) =
        remoteDataSource.register(email, password, name)

    override suspend fun login(email: String, password: String) =
        remoteDataSource.login(email, password)

    override suspend fun refresh(refreshToken: String) =
        remoteDataSource.refresh(refreshToken)

    override suspend fun logout(accessToken: String, refreshToken: String) =
        remoteDataSource.logout(accessToken, refreshToken)

    override suspend fun me(accessToken: String) =
        remoteDataSource.me(accessToken)
}
