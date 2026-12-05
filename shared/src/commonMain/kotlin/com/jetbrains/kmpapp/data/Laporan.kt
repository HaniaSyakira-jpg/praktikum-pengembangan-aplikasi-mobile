
package com.jetbrains.kmpapp.data

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val status: StatusLaporan,
    val fotoUrl: String? = null
)
