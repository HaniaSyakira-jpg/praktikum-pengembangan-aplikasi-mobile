package com.jetbrains.kmpapp.data

import android.content.Context
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import app.cash.sqldelight.db.SqlDriver
import com.jetbrains.kmpapp.db.LaporKampusDb

actual class DriverFactory(
    private val context: Context
) {
    actual fun createDriver(): SqlDriver {
        return AndroidSqliteDriver(
            schema = LaporKampusDb.Schema,
            context = context,
            name = "laporkampus.db"
        )
    }
}
