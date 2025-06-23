package com.pacbittencourt.divideai

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform