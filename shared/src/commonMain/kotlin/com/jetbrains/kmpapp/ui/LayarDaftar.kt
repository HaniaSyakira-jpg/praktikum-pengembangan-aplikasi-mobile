
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarDaftar(mode: Int = 1) {
    val daftar = listOf(
        "Proyektor mati",
        "AC mati",
        "Keran bocor"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = when (mode) {
            1 -> Arrangement.spacedBy(16.dp)
            2 -> Arrangement.SpaceBetween
            else -> Arrangement.Center
        }
    ) {
        Text("Laporan Kampus", fontSize = 24.sp)

        daftar.forEach {
            Text(it, fontSize = 16.sp)
        }
    }
}
