
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.jetbrains.kmpapp.data.daftarContoh

@Composable
fun LatihanKartu() {
    Column {
        // Cara 1: menggunakan parameter utama
        KartuLaporan(daftarContoh[0])

        // Cara 2: menggunakan parameter ringkas
        KartuLaporan(
            laporan = daftarContoh[1],
            ringkas = true
        )

        // Cara 3: menggunakan lambda onKlik
        KartuLaporan(
            laporan = daftarContoh[2],
            onKlik = {
                println("Laporan dipilih")
            }
        )
    }
}
