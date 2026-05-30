package ru.hitsedu.planka.auth.domain.usecase

import ru.hitsedu.planka.auth.domain.repository.AuthRepository

class LogoutUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(accessToken: String, refreshToken: String) =
        repository.logout(accessToken, refreshToken)
}
