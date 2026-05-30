package ru.hitsedu.planka.features.auth.signin

import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.features.auth.model.AlertState

data class SignInUiState(
    val email: String = "",
    val password: String = "",
    val showPassword: Boolean = false,
    val isLoading: Boolean = false,
    val alert: AlertState? = null,
    val authSuccess: AuthTokenPair? = null,
)
