package ru.hitsedu.planka.core.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.session.PlankaSessionService

class SessionViewModel(
    private val sessionService: PlankaSessionService,
) : ViewModel() {
    private val _state = MutableStateFlow<SessionState>(SessionState.Loading)
    val state: StateFlow<SessionState> = _state.asStateFlow()

    fun restoreSession() {
        viewModelScope.launch {
            _state.value = if (sessionService.restore()) {
                SessionState.Authenticated
            } else {
                SessionState.Unauthenticated
            }
        }
    }

    fun handleAuthSuccess(tokens: AuthTokenPair) {
        sessionService.save(tokens)
        _state.value = SessionState.Authenticated
    }

    fun logout() {
        _state.value = SessionState.Unauthenticated
        viewModelScope.launch {
            sessionService.logout()
        }
    }
}
