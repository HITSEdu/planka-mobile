package ru.hitsedu.planka.auth

import io.ktor.client.engine.HttpClientEngine
import kotlinx.coroutines.CancellationException
import ru.hitsedu.planka.auth.data.remote.KtorAuthRemoteDataSource
import ru.hitsedu.planka.auth.data.repository.DefaultAuthRepository
import ru.hitsedu.planka.auth.domain.model.PlankaApiException

class PlankaAuthService(
    baseUrl: String = PlankaAPIConfig.DEFAULT_BASE_URL,
    engine: HttpClientEngine? = null,
) {
    private val repository = DefaultAuthRepository(
        remoteDataSource = KtorAuthRemoteDataSource(baseUrl = baseUrl, engine = engine),
    )

    @Throws(PlankaApiException::class, CancellationException::class)
    suspend fun register(email: String, password: String, name: String?) =
        repository.register(email, password, name)

    @Throws(PlankaApiException::class, CancellationException::class)
    suspend fun login(email: String, password: String) =
        repository.login(email, password)

    @Throws(PlankaApiException::class, CancellationException::class)
    suspend fun refresh(refreshToken: String) =
        repository.refresh(refreshToken)

    @Throws(PlankaApiException::class, CancellationException::class)
    suspend fun logout(accessToken: String, refreshToken: String) =
        repository.logout(accessToken, refreshToken)

    @Throws(PlankaApiException::class, CancellationException::class)
    suspend fun me(accessToken: String) =
        repository.me(accessToken)
}
