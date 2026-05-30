package ru.hitsedu.planka.auth.domain.usecase

import ru.hitsedu.planka.auth.domain.repository.AuthRepository

class RegisterUseCase(private val repository: AuthRepository) {
    suspend operator fun invoke(email: String, password: String, name: String?) =
        repository.register(email, password, name)
}
