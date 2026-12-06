
package com.jetbrains.kmpapp.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object PenyimpananLaporan {

    private val _daftar = MutableStateFlow(
        listOf(
            Laporan(
                id = 1,
                judul = "Jalan rusak",
                lokasi = "Gedung A",
                status = StatusLaporan.Baru
            ),
            Laporan(
                id = 2,
                judul = "Lampu mati",
                lokasi = "Gedung B",
                status = StatusLaporan.Diproses
            ),
            Laporan(
                id = 3,
                judul = "Keran bocor",
                lokasi = "Gedung C",
                status = StatusLaporan.Baru
            )
        )
    )

    val daftar = _daftar.asStateFlow()

    fun tambah(judul: String, lokasi: String) {
        _daftar.update { lama ->
            lama + Laporan(
                id = (lama.maxOfOrNull { it.id } ?: 0) + 1,
                judul = judul,
                lokasi = lokasi,
                status = StatusLaporan.Baru
            )
        }
    }

    fun ubahStatus(id: Int, statusBaru: StatusLaporan) {
        _daftar.update { semua ->
            semua.map { laporan ->
                if (laporan.id == id) {
                    laporan.copy(status = statusBaru)
                } else {
                    laporan
                }
            }
        }
    }
}
