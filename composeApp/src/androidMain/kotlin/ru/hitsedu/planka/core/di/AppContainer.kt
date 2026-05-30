package ru.hitsedu.planka.core.di

import android.content.Context
import ru.hitsedu.planka.auth.PlankaAPIConfig
import ru.hitsedu.planka.auth.PlankaAuthService
import ru.hitsedu.planka.auth.data.remote.KtorAuthRemoteDataSource
import ru.hitsedu.planka.auth.data.repository.DefaultAuthRepository
import ru.hitsedu.planka.auth.domain.repository.AuthRepository
import ru.hitsedu.planka.auth.domain.usecase.LoginUseCase
import ru.hitsedu.planka.auth.domain.usecase.RegisterUseCase
import ru.hitsedu.planka.core.session.SharedPreferencesTokenStorage
import ru.hitsedu.planka.session.PlankaSessionService

class AppContainer(context: Context) {
    private val tokenStorage = SharedPreferencesTokenStorage(context.applicationContext)
    private val baseUrl = PlankaAPIConfig.DEFAULT_BASE_URL.removeSuffix("/")

    val authRepository: AuthRepository = DefaultAuthRepository(
        remoteDataSource = KtorAuthRemoteDataSource(baseUrl = baseUrl),
    )

    val loginUseCase = LoginUseCase(authRepository)
    val registerUseCase = RegisterUseCase(authRepository)
    val sessionService = PlankaSessionService(
        storage = tokenStorage,
        authService = PlankaAuthService(baseUrl = baseUrl),
    )
}
