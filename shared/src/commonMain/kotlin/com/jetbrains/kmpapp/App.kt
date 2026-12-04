
package com.jetbrains.kmpapp

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.jetbrains.kmpapp.model.SumberLaporanPalsu
import com.jetbrains.kmpapp.model.ukurCoroutines
import com.jetbrains.kmpapp.model.ujiCollectDuaKali
import com.jetbrains.kmpapp.model.ujiOperatorFlow
import com.jetbrains.kmpapp.news.NewsFeedScreen
import kotlinx.coroutines.flow.collect

@Composable
fun App() {
    MaterialTheme {
        NewsFeedScreen()

        LaunchedEffect(Unit) {
            ukurCoroutines()
            ujiCollectDuaKali()
            ujiOperatorFlow()

            SumberLaporanPalsu().pantau(7).collect {
                println("Laporan: ${it.status}")
            }
        }
    }
}
