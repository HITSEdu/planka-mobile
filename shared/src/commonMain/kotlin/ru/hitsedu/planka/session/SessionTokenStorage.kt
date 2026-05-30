package ru.hitsedu.planka.session

import ru.hitsedu.planka.auth.domain.model.AuthTokenPair

interface SessionTokenStorage {
    fun load(): AuthTokenPair?
    fun save(tokens: AuthTokenPair)
    fun clear()
}
