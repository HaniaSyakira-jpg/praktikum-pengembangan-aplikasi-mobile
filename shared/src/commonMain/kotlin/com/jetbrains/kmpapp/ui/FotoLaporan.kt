
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FotoLaporan(tukarUrutan: Boolean = false) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
    ) {
        if (tukarUrutan) {
            LabelStatus("Baru")
            FotoLaporanBackground()
        } else {
            FotoLaporanBackground()
            LabelStatus("Baru")
        }
    }
}

@Composable
private fun FotoLaporanBackground() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.LightGray),
        contentAlignment = Alignment.Center
    ) {
        Text("Belum ada foto")
    }
}

@Composable
fun KartuLaporan(tukarUrutan: Boolean = false) {
    FotoLaporan(tukarUrutan)
}

@Composable
fun ContohPadding() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Padding sebelum background")
        Text(
            text = "Contoh pertama",
            modifier = Modifier
                .padding(16.dp)
                .background(Color.Yellow)
                .padding(8.dp)
        )

        Spacer(Modifier.height(24.dp))

        Text("Background sebelum padding")
        Text(
            text = "Contoh kedua",
            modifier = Modifier
                .background(Color.Cyan)
                .padding(16.dp)
                .padding(8.dp)
        )
    }
}
