package ru.hitsedu.planka.auth.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import ru.hitsedu.planka.auth.domain.model.AuthTokenPair
import ru.hitsedu.planka.auth.domain.model.PlankaApiException
import ru.hitsedu.planka.auth.domain.model.UserProfile

class KtorAuthRemoteDataSource(
    private val baseUrl: String,
    engine: HttpClientEngine? = null,
) : AuthRemoteDataSource {
    private val normalizedBaseUrl = baseUrl.removeSuffix("/")

    private val http = HttpClient(engine ?: defaultHttpClientEngine()) {
        install(ContentNegotiation) {
            json(
                Json {
                    ignoreUnknownKeys = true
                    explicitNulls = false
                }
            )
        }
    }

    override suspend fun register(email: String, password: String, name: String?): AuthTokenPair {
        val response = safeRequest {
            http.post("$normalizedBaseUrl/auth/register") {
                contentType(ContentType.Application.Json)
                setBody(RegisterRequest(email = email, password = password, name = name))
            }
        }
        return response.body<TokenResponse>().tokenPair
    }

    override suspend fun login(email: String, password: String): AuthTokenPair {
        val response = safeRequest {
            http.post("$normalizedBaseUrl/auth/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(email = email, password = password))
            }
        }
        return response.body<TokenResponse>().tokenPair
    }

    override suspend fun refresh(refreshToken: String): AuthTokenPair {
        val response = safeRequest {
            http.post("$normalizedBaseUrl/auth/refresh") {
                contentType(ContentType.Application.Json)
                setBody(RefreshRequest(refreshToken = refreshToken))
            }
        }
        return response.body<TokenResponse>().tokenPair
    }

    override suspend fun logout(accessToken: String, refreshToken: String) {
        runCatching {
            safeRequest {
                http.post("$normalizedBaseUrl/auth/logout") {
                    bearerAuth(accessToken)
                    contentType(ContentType.Application.Json)
                    setBody(LogoutRequest(refreshToken = refreshToken))
                }
            }
        }
    }

    override suspend fun me(accessToken: String): UserProfile {
        val response = safeRequest {
            http.get("$normalizedBaseUrl/auth/me") {
                bearerAuth(accessToken)
            }
        }
        return response.body<UserResponse>().let {
            UserProfile(id = it.id, email = it.email, name = it.name)
        }
    }

    private suspend fun safeRequest(block: suspend () -> HttpResponse): HttpResponse {
        val response = try {
            block()
        } catch (error: PlankaApiException) {
            throw error
        } catch (error: Throwable) {
            throw PlankaApiException.Transport(error)
        }

        if (!response.status.isSuccess()) {
            val payload = runCatching { response.body<APIErrorPayload>() }.getOrNull()
            throw PlankaApiException.Http(
                statusCode = response.status.value,
                serverMessage = payload?.error,
            )
        }

        return response
    }
}

@Serializable
private data class RegisterRequest(
    val email: String,
    val password: String,
    val name: String?,
)

@Serializable
private data class LoginRequest(
    val email: String,
    val password: String,
)

@Serializable
private data class RefreshRequest(
    @SerialName("refresh_token")
    val refreshToken: String,
)

@Serializable
private data class LogoutRequest(
    @SerialName("refresh_token")
    val refreshToken: String,
)

@Serializable
private data class TokenResponse(
    @SerialName("access_token")
    val accessToken: String,
    @SerialName("refresh_token")
    val refreshToken: String,
) {
    val tokenPair: AuthTokenPair
        get() = AuthTokenPair(accessToken = accessToken, refreshToken = refreshToken)
}

@Serializable
private data class UserResponse(
    val id: String,
    val email: String,
    val name: String,
)

@Serializable
private data class APIErrorPayload(
    val error: String,
)
