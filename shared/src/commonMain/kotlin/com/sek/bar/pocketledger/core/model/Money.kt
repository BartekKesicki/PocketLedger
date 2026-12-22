package com.sek.bar.pocketledger.core.model

data class Money(
    val minorUnits: Long,
    val currency: Currency
)
