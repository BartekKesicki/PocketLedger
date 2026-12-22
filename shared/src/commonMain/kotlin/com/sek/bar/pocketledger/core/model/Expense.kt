package com.sek.bar.pocketledger.core.model

import kotlin.time.Instant

data class Expense(
    val id: String,
    val money: Money,
    val category: ExpenseCategory,
    val description: String,
    val createdAt: Instant
)