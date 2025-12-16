package com.chikivision.aibridge

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform