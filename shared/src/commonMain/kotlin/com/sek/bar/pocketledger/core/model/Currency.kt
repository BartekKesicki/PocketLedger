package com.sek.bar.pocketledger.core.model

enum class Currency(
    val code: String,
    val fractionDigits: Int
) {
    PLN("PLN", 2),
    EUR("EUR", 2),
    USD("USD", 2),
    GBP("GBP", 2),
    CHF("CHF", 2),
    JPY("JPY", 0),
    KWD("KWD", 3)
}