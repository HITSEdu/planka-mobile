package ru.hitsedu.planka.features.auth.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.hitsedu.planka.auth.domain.usecase.RegisterUseCase
import ru.hitsedu.planka.features.auth.model.AlertState
import ru.hitsedu.planka.features.auth.model.authMessage

class SignUpViewModel(
    private val registerUseCase: RegisterUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(SignUpUiState())
    val state: StateFlow<SignUpUiState> = _state.asStateFlow()

    fun onEmailChange(value: String) {
        _state.update { it.copy(email = value) }
    }

    fun onNameChange(value: String) {
        _state.update { it.copy(name = value) }
    }

    fun onPasswordChange(value: String) {
        _state.update { it.copy(password = value) }
    }

    fun onConfirmPasswordChange(value: String) {
        _state.update { it.copy(confirmPassword = value) }
    }

    fun onPasswordVisibilityChange() {
        _state.update { it.copy(showPassword = !it.showPassword) }
    }

    fun register() {
        val state = _state.value
        val emailTrimmed = state.email.trim()
        val nameTrimmed = state.name.trim()

        when {
            emailTrimmed.isEmpty() -> showAlert("Ошибка", "Email обязателен.")
            state.password.length < 8 -> showAlert("Ошибка", "Пароль должен быть минимум 8 символов.")
            state.password != state.confirmPassword -> showAlert("Ошибка", "Пароли не совпадают.")
            else -> {
                _state.update { it.copy(isLoading = true, alert = null) }
                viewModelScope.launch {
                    runCatching {
                        registerUseCase(
                            email = emailTrimmed,
                            password = state.password,
                            name = nameTrimmed.ifEmpty { null },
                        )
                    }
                        .onSuccess { tokens ->
                            _state.update { it.copy(isLoading = false, authSuccess = tokens) }
                        }
                        .onFailure { error ->
                            _state.update {
                                it.copy(
                                    isLoading = false,
                                    alert = AlertState("Не удалось зарегистрироваться", error.authMessage()),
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
