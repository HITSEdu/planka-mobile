package ru.hitsedu.planka.session

import io.ktor.client.engine.HttpClientEngine
import kotlinx.coroutines.CancellationException
import ru.hitsedu.planka.auth.PlankaAPIConfig
import ru.hitsedu.planka.auth.PlankaAuthService
import ru.hitsedu.planka.auth.domain.model.AuthTokenPair

class PlankaSessionService(
    private val storage: SessionTokenStorage,
    private val authService: PlankaAuthService,
) {
    constructor(
        baseUrl: String = PlankaAPIConfig.DEFAULT_BASE_URL,
        storage: SessionTokenStorage,
        engine: HttpClientEngine? = null,
    ) : this(
        storage = storage,
        authService = PlankaAuthService(baseUrl = baseUrl, engine = engine),
    )

    suspend fun restore(): Boolean {
        val tokens = storage.load() ?: return false

        return try {
            val freshTokens = authService.refresh(tokens.refreshToken)
            storage.save(freshTokens)
            true
        } catch (error: CancellationException) {
            throw error
        } catch (_: Throwable) {
            storage.clear()
            false
        }
    }

    fun save(tokens: AuthTokenPair) {
        storage.save(tokens)
    }

    fun clear() {
        storage.clear()
    }

    suspend fun logout() {
        val tokens = storage.load()
        storage.clear()

        if (tokens == null) {
            return
        }

        try {
            authService.logout(
                accessToken = tokens.accessToken,
                refreshToken = tokens.refreshToken,
            )
        } catch (error: CancellationException) {
            throw error
        } catch (_: Throwable) {
            // Logging out is best-effort after local session has already been cleared.
        }
    }
}
