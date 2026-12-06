package com.jetbrains.kmpapp.ui

import com.jetbrains.kmpapp.data.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState

    data class Berhasil(
        val laporan: List<Laporan>
    ) : DaftarUiState

    data class Gagal(
        val pesan: String
    ) : DaftarUiState

    // Keadaan keempat untuk tantangan
    data object Kosong : DaftarUiState
}