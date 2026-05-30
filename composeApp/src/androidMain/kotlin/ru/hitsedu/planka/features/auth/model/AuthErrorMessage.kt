package ru.hitsedu.planka.features.auth.model

import ru.hitsedu.planka.auth.domain.model.PlankaApiException

internal fun Throwable.authMessage(): String =
    (this as? PlankaApiException)?.userMessage ?: "Неизвестная ошибка."
