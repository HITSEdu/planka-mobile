package ru.hitsedu.planka.features.auth.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.hitsedu.planka.auth.domain.usecase.LoginUseCase
import ru.hitsedu.planka.features.auth.model.AlertState
import ru.hitsedu.planka.features.auth.model.authMessage

class SignInViewModel(
    private val loginUseCase: LoginUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(SignInUiState())
    val state: StateFlow<SignInUiState> = _state.asStateFlow()

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value) }
    }

    fun onPasswordVisibilityChange() {
        _state.update { it.copy(showPassword = !it.showPassword) }
    }

    fun login() {
        val state = _state.value
        val emailTrimmed = state.email.trim()

        when {
            emailTrimmed.isEmpty() -> showAlert("Ошибка", "Email обязателен.")
            state.password.isEmpty() -> showAlert("Ошибка", "Пароль обязателен.")
            else -> {
                _state.update { it.copy(isLoading = true, alert = null) }
                viewModelScope.launch {
                    runCatching { loginUseCase(emailTrimmed, state.password) }
                        .onSuccess { tokens ->
                            _state.update { it.copy(isLoading = false, authSuccess = tokens) }
                        }
                        .onFailure { error ->
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    alert = AlertState("Не удалось войти", error.authMessage()),
                                )
                            }
                        }
                }
            }
        }
    }

    fun consumeAuthSuccess() {
        _state.update { it.copy(authSuccess = null) }
    }

    fun dismissAlert() {
        _state.update { it.copy(alert = null) }
    }

    private fun showAlert(title: String, message: String) {
        _state.update { it.copy(alert = AlertState(title, message)) }
    }
}
