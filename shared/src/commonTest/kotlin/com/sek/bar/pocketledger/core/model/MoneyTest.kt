package com.sek.bar.pocketledger.core.model

import kotlin.test.Test
import kotlin.test.assertEquals

class MoneyTest {

    @Test
    fun `should store amount and currency`() {
        val money = Money(
            minorUnits = 1250,
            currency = Currency.PLN
        )

        assertEquals(1250L, money.minorUnits)
        assertEquals(Currency.PLN, money.currency)
    }

    @Test
    fun `should support currencies with different fraction digits`() {
        val jpy = Money(500, Currency.JPY)
        val kwd = Money(1250, Currency.KWD)

        assertEquals(0, jpy.currency.fractionDigits)
        assertEquals(3, kwd.currency.fractionDigits)
    }
}