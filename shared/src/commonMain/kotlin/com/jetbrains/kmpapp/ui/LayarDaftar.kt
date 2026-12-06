package com.jetbrains.kmpapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LayarDaftar(viewModel: DaftarViewModel) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Laporan Kampus",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val keadaan = state) {
            is DaftarUiState.Memuat -> {
                CircularProgressIndicator()
                Text("Memuat laporan...")
            }

            is DaftarUiState.Berhasil -> {
                keadaan.laporan.forEach { laporan ->
                    KartuLaporan(laporan = laporan)
                }
            }

            is DaftarUiState.Gagal -> {
                Text(keadaan.pesan)

                Button(
                    onClick = { viewModel.muatLaporan() }
                ) {
                    Text("Coba lagi")
                }
            }

            is DaftarUiState.Kosong -> {
                Text("Belum ada laporan.")
                Button(
                    onClick = { viewModel.muatLaporan() }
                ) {
                    Text("Muat ulang")
                }
            }
        }
    }
}