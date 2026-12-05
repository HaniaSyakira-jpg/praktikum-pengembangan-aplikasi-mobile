
package com.jetbrains.kmpapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.ui.*

@Composable
fun App() {
    var halaman by remember { mutableIntStateOf(0) }
    var mode by remember { mutableIntStateOf(1) }
    var tukar by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Latihan Praktikum PAM", style = MaterialTheme.typography.titleLarge)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Button(onClick = { halaman = 0 }) { Text("Awal") }
            Button(onClick = { halaman = 1 }) { Text("Layar Daftar") }
            Button(onClick = { halaman = 2 }) { Text("Baris Lokasi") }
            Button(onClick = { halaman = 3 }) { Text("Box") }
            Button(onClick = { halaman = 4 }) { Text("Padding") }
        }

        HorizontalDivider()

        when (halaman) {
            0 -> {
                SapaanPelapor(nama = "Rina")
                TombolAksi(
                    onKirim = { println("Laporan dikirim") },
                    onSimpan = { println("Draft disimpan") },
                    onBatal = { println("Aksi dibatalkan") }
                )
            }

            1 -> {
                Text("Nomor 1 - Layar Daftar")
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Button(onClick = { mode = 1 }) { Text("SpacedBy") }
                    Button(onClick = { mode = 2 }) { Text("SpaceBetween") }
                    Button(onClick = { mode = 3 }) { Text("Center") }
                }
                LayarDaftar(mode)
            }

            2 -> {
                Text("Nomor 2 - Baris Lokasi")
                BarisLokasi(
                    lokasi = "Gedung Kuliah Umum 1",
                    waktu = "08.10"
                )
            }

            3 -> {
                Text("Nomor 3 - Box")
                Button(onClick = { tukar = !tukar }) {
                    Text("Tukar urutan anak Box")
                }
                KartuLaporan(tukarUrutan = tukar)
            }

            4 -> {
                Text("Nomor 4 - Urutan Modifier")
                ContohPadding()
            }
        }
    }
}
