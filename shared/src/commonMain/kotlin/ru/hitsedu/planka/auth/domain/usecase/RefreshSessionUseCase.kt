package ru.hitsedu.planka.auth.domain.usecase

import ru.hitsedu.planka.auth.domain.repository.AuthRepository

class RefreshSessionUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(refreshToken: String) = repository.refresh(refreshToken)
}
