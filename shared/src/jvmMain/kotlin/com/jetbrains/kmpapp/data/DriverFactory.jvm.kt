package com.jetbrains.kmpapp.data

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import app.cash.sqldelight.db.SqlDriver
import com.jetbrains.kmpapp.db.LaporKampusDb

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val driver = JdbcSqliteDriver(
            url = "jdbc:sqlite:laporkampus.db"
        )

        LaporKampusDb.Schema.create(driver)
        return driver
    }
}
