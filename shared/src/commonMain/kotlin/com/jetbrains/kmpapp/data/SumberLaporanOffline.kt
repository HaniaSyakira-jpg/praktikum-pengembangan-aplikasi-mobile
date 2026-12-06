package com.jetbrains.kmpapp.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.jetbrains.kmpapp.db.LaporKampusDb
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SumberLaporanOffline(
    private val database: LaporKampusDb,
    private val sumberJaringan: SumberLaporan
) : SumberLaporan {

    private val queries = database.laporanQueries

    fun pantauSemua(): Flow<List<Laporan>> {
        return queries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar ->
                daftar.map { item ->
                    Laporan(
                        id = item.id.toInt(),
                        judul = item.judul,
                        lokasi = item.lokasi,
                        status = when (item.status.lowercase()) {
                            "diproses" -> StatusLaporan.Diproses
                            "selesai" -> StatusLaporan.Selesai
                            else -> StatusLaporan.Baru
                        },
                        fotoUrl = item.fotoUrl
                    )
                }
            }
    }

    suspend fun segarkan() {
        // Ambil data jaringan terlebih dahulu.
        // Jika gagal, data lokal tidak dihapus.
        val dataTerbaru = sumberJaringan.semua()

        queries.transaction {
            queries.hapusSemua()

            dataTerbaru.forEach { laporan ->
                queries.simpan(
                    id = laporan.id.toLong(),
                    judul = laporan.judul,
                    lokasi = laporan.lokasi,
                    status = laporan.status.name,
                    fotoUrl = laporan.fotoUrl
                )
            }
        }
    }

    override suspend fun semua(): List<Laporan> {
        return queries.semua().executeAsList().map { item ->
            Laporan(
                id = item.id.toInt(),
                judul = item.judul,
                lokasi = item.lokasi,
                status = when (item.status.lowercase()) {
                    "diproses" -> StatusLaporan.Diproses
                    "selesai" -> StatusLaporan.Selesai
                    else -> StatusLaporan.Baru
                },
                fotoUrl = item.fotoUrl
            )
        }
    }

    override suspend fun kirim(laporan: Laporan): Laporan {
        val hasil = sumberJaringan.kirim(laporan)

        queries.simpan(
            id = hasil.id.toLong(),
            judul = hasil.judul,
            lokasi = hasil.lokasi,
            status = hasil.status.name,
            fotoUrl = hasil.fotoUrl
        )

        return hasil
    }
}
