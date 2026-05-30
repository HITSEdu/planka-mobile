package ru.hitsedu.planka.auth.domain.model

sealed class PlankaApiException(message: String? = null, cause: Throwable? = null) : Exception(message, cause) {
    class Transport(cause: Throwable) : PlankaApiException(cause = cause)
    data object InvalidResponse : PlankaApiException()
    data class Http(val statusCode: Int, val serverMessage: String?) : PlankaApiException(serverMessage)

    val userMessage: String
        get() = when (this) {
            is Transport -> "Проблема с сетью. Попробуйте позже."
            InvalidResponse -> "Некорректный ответ сервера."
            is Http -> serverMessage ?: "Ошибка сервера."
        }
}
