package ru.hitsedu.planka.features.auth.signup

import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.features.auth.model.AlertState

data class SignUpUiState(
    val email: String = "",
    val name: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val showPassword: Boolean = false,
    val isLoading: Boolean = false,
    val alert: AlertState? = null,
    val authSuccess: AuthTokenPair? = null,
)
