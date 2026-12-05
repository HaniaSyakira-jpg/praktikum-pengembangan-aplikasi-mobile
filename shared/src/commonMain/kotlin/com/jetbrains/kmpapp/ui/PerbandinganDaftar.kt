
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.jetbrains.kmpapp.data.Laporan
import com.jetbrains.kmpapp.data.StatusLaporan

val laporan200 = List(200) { index ->
    Laporan(
        id = index + 1,
        judul = "Laporan ${index + 1}",
        lokasi = "Gedung ${index + 1}",
        status = when (index % 3) {
            0 -> StatusLaporan.Baru
            1 -> StatusLaporan.Diproses
            else -> StatusLaporan.Selesai
        }
    )
}

@Composable
fun DaftarDenganColumn() {
    Column {
        laporan200.forEach { laporan ->
            KartuLaporan(laporan)
        }
    }
}

@Composable
fun DaftarDenganLazyColumn() {
    LazyColumn {
        items(
            items = laporan200,
            key = { it.id }
        ) { laporan ->
            KartuLaporan(laporan)
        }
    }
}
