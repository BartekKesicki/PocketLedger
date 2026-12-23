package com.sek.bar.pocketledger.data.local

import androidx.room3.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class ExpenseDaoTest {

    @Test
    fun insertAndFindByIdReturnsSavedExpense() = runTest {
        val database = Room.inMemoryDatabaseBuilder<AppDatabase>()
            .setDriver(BundledSQLiteDriver())
            .build()

        try {
            val dao = database.expenseDao()

            val expense = ExpenseEntity(
                id = "test-expense-1",
                amountMinorUnits = 2599L,
                currencyCode = "PLN",
                categoryCode = "FOOD",
                description = "Lunch",
                createdAtEpochMillis = 1_798_042_396_361L
            )

            dao.insert(expense)

            val result = dao.findById(expense.id)

            assertNotNull(result)
            assertEquals(expense, result)
        } finally {
            database.close()
        }
    }
}