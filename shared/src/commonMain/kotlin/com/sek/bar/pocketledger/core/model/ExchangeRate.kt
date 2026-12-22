package com.sek.bar.pocketledger.core.model

import kotlin.time.Instant

data class ExchangeRate(
    val baseCurrency: Currency,
    val targetCurrency: Currency,
    val rate: String,
    val fetchedAt: Instant
)