package com.sek.bar.pocketledger.data.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey
    val id: String,
    val amountMinorUnits: Long,
    val currencyCode: String,
    val categoryCode: String,
    val description: String,
    val createdAtEpochMillis: Long
)