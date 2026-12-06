package com.jetbrains.kmpapp.data

interface SumberLaporan {
    suspend fun semua(): List<Laporan>
    suspend fun kirim(laporan: Laporan): Laporan
}

class SumberLaporanJaringan(
    private val api: LaporanApi
) : SumberLaporan {

    override suspend fun semua(): List<Laporan> {
        return api.semua().map { it.keLaporan() }
    }

    override suspend fun kirim(laporan: Laporan): Laporan {
        return api.kirim(laporan.keDto()).keLaporan()
    }
}