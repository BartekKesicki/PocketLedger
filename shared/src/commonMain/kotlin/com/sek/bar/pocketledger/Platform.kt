package com.sek.bar.pocketledger

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
