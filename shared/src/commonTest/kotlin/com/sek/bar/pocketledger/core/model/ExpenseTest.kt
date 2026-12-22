package com.sek.bar.pocketledger.core.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotEquals
import kotlin.time.Instant

class ExpenseTest {

    @Test
    fun `should create expense with expected values`() {
        val createdAt = Instant.fromEpochMilliseconds(1_000_000L)

        val expense = Expense(
            id = "expense-1",
            money = Money(1250, Currency.PLN),
            category = ExpenseCategory.FOOD,
            description = "Lunch",
            createdAt = createdAt
        )

        assertEquals("expense-1", expense.id)
        assertEquals(Money(1250, Currency.PLN), expense.money)
        assertEquals(ExpenseCategory.FOOD, expense.category)
        assertEquals("Lunch", expense.description)
        assertEquals(createdAt, expense.createdAt)
    }

    @Test
    fun `should allow empty description`() {
        val expense = Expense(
            id = "expense-2",
            money = Money(500, Currency.PLN),
            category = ExpenseCategory.TRANSPORT,
            description = "",
            createdAt = Instant.fromEpochMilliseconds(1_000_000L)
        )

        assertEquals("", expense.description)
    }

    @Test
    fun `expenses with different ids should not be equal`() {
        val createdAt = Instant.fromEpochMilliseconds(1_000_000L)

        val first = Expense(
            id = "expense-1",
            money = Money(1000, Currency.PLN),
            category = ExpenseCategory.FOOD,
            description = "Lunch",
            createdAt = createdAt
        )

        val second = first.copy(id = "expense-2")

        assertNotEquals(first, second)
    }
}