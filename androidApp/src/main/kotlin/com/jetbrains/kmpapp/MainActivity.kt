
package com.jetbrains.kmpapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import com.jetbrains.kmpapp.data.DriverFactory
import com.jetbrains.kmpapp.db.LaporKampusDb

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val driver = DriverFactory(applicationContext).createDriver()
        val database = LaporKampusDb(driver)

        setContent {
            Column {
                TombolFoto()
                App(database = database)
            }
        }
    }
}
