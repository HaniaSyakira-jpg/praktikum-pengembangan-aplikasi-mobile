package com.jetbrains.kmpapp.data

import kotlin.test.Test
import kotlin.test.assertEquals
import com.jetbrains.kmpapp.db.LaporKampusDb

class TesDatabaseTest {

    @Test
    fun testSimpanDuaLaporan() {
        val driver = DriverFactory().createDriver()
        val database = LaporKampusDb(driver)
        val queries = database.laporanQueries

        queries.hapusSemua()

        queries.simpan(
            id = 1,
            judul = "Jalan Rusak",
            lokasi = "Gerbang Kampus",
            status = "Menunggu",
            fotoUrl = null
        )

        queries.simpan(
            id = 2,
            judul = "Lampu Mati",
            lokasi = "Gedung Kuliah",
            status = "Diproses",
            fotoUrl = null
        )

        val hasil = queries.semua().executeAsList()

        println("=== DATA LAPORAN ===")
        hasil.forEach { println(it) }

        assertEquals(2, hasil.size)

        driver.close()
    }
}
