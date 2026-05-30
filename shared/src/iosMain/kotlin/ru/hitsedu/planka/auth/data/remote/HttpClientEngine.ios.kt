package ru.hitsedu.planka.auth.data.remote

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin

actual fun defaultHttpClientEngine(): HttpClientEngine = Darwin.create()
