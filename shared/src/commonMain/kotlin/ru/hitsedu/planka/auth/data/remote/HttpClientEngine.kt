package ru.hitsedu.planka.auth.data.remote

import io.ktor.client.engine.HttpClientEngine

expect fun defaultHttpClientEngine(): HttpClientEngine
