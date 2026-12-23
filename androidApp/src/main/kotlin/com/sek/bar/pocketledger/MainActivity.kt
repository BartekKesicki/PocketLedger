package com.sek.bar.pocketledger

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.sek.bar.pocketledger.data.local.ExpenseEntity
import com.sek.bar.pocketledger.data.local.getDatabaseBuilder
import com.sek.bar.pocketledger.data.local.getRoomDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        val database = getRoomDatabase(
            getDatabaseBuilder(applicationContext)
        )

        lifecycleScope.launch(Dispatchers.IO) {
            val expense = ExpenseEntity(
                id = "room-smoke-test",
                amountMinorUnits = 1250L,
                currencyCode = "PLN",
                categoryCode = "FOOD",
                description = "Room smoke test",
                createdAtEpochMillis = System.currentTimeMillis()
            )

            database.expenseDao().insert(expense)

            val savedExpense = database.expenseDao()
                .findById(expense.id)

            Log.d("PocketLedgerDB", "Saved expense: $savedExpense")
        }

        setContent {
            App()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}