package ru.hitsedu.planka

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform