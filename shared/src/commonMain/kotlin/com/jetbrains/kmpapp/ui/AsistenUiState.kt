package com.jetbrains.kmpapp.ui

import com.jetbrains.kmpapp.data.SaranLaporan

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState

    data class Saran(
        val data: SaranLaporan
    ) : AsistenUiState

    data class Gagal(
        val pesan: String
    ) : AsistenUiState
}