package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class LaporanDto(
    val id: Int = 0,
    val judul: String,
    val lokasi: String,
    val status: String = "Baru",
    val fotoUrl: String? = null
)

fun LaporanDto.keLaporan(): Laporan {
    val statusLaporan = when (status.lowercase()) {
        "diproses" -> StatusLaporan.Diproses
        "selesai" -> StatusLaporan.Selesai
        else -> StatusLaporan.Baru
    }

    return Laporan(
        id = id,
        judul = judul,
        lokasi = lokasi,
        status = statusLaporan,
        fotoUrl = fotoUrl
    )
}

fun Laporan.keDto(): LaporanDto {
    return LaporanDto(
        id = id,
        judul = judul,
        lokasi = lokasi,
        status = status.name,
        fotoUrl = fotoUrl
    )
}