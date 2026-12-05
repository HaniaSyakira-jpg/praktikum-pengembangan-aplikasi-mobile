
package com.jetbrains.kmpapp.ui

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val deskripsi: String = "",
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = judul.trim().length >= 3 &&
                lokasi.isNotBlank() &&
                !sedangMengirim

    val pesanGalatJudul: String?
        get() = if (judul.isNotBlank() && judul.trim().length < 3) {
            "Judul minimal 3 huruf"
        } else {
            null
        }
}
