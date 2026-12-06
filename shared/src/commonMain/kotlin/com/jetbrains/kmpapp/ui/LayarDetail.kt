
package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jetbrains.kmpapp.data.PenyimpananLaporan
import com.jetbrains.kmpapp.data.StatusLaporan

@Composable
fun LayarDetail(
    state: DetailUiState,
    kembali: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(onClick = kembali) {
            Text("Kembali")
        }

        when (state) {
            DetailUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Memuat laporan...")
            }

            DetailUiState.TidakDitemukan -> {
                Text(
                    text = "Laporan tidak ditemukan",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            is DetailUiState.Ada -> {
                val laporan = state.laporan

                Text(
                    text = laporan.judul,
                    style = MaterialTheme.typography.headlineMedium
                )

                Text("ID Laporan: ${laporan.id}")
                Text("Lokasi: ${laporan.lokasi}")
                Text("Status: ${laporan.status}")

                Spacer(modifier = Modifier.height(8.dp))

                Text("Ubah status laporan:")

                Button(
                    onClick = {
                        val statusBerikutnya = when (laporan.status) {
                            StatusLaporan.Baru -> StatusLaporan.Diproses
                            StatusLaporan.Diproses -> StatusLaporan.Selesai
                            StatusLaporan.Selesai -> StatusLaporan.Baru
                        }

                        PenyimpananLaporan.ubahStatus(
                            id = laporan.id,
                            statusBaru = statusBerikutnya
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Ubah ke status berikutnya")
                }
            }
        }
    }
}
