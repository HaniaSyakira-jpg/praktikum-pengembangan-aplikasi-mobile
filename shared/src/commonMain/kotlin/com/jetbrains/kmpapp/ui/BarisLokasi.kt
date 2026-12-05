
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun BarisLokasi(lokasi: String, waktu: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = lokasi,
            modifier = Modifier.weight(2f)
        )
        Text(
            text = waktu,
            modifier = Modifier.weight(1f),
            color = Color.Gray
        )
    }
}
