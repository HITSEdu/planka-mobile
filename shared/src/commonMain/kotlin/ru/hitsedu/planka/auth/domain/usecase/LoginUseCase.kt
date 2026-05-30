package ru.hitsedu.planka.auth.domain.usecase

import ru.hitsedu.planka.auth.domain.repository.AuthRepository

class LoginUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String) = repository.login(email, password)
}
