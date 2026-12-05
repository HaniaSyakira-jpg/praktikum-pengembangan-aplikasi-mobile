
package com.jetbrains.kmpapp.data

fun laporanBelumSelesai(
    daftar: List<Laporan>
): List<Laporan> {
    return daftar
        .filter { it.status != StatusLaporan.Selesai }
        .sortedByDescending { it.id }
}
