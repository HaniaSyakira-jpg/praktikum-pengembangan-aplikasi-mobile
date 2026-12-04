
package com.jetbrains.kmpapp.model

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlin.time.TimeSource

suspend fun ambilLaporan(id: Int): Laporan {
    delay(1000)
    return Laporan(id, "Proyektor mati", "GKU 1 R201", null)
}

suspend fun ambilRiwayat(id: Int): List<String> {
    delay(1500)
    return listOf("Dikirim 08.10", "Diterima 08.40")
}

suspend fun muatDetail(id: Int): Laporan {
    return withContext(Dispatchers.IO) {
        ambilLaporan(id)
    }
}

suspend fun ukurCoroutines() = coroutineScope {
    val mulaiBersamaan = TimeSource.Monotonic.markNow()

    val laporan = async { ambilLaporan(7) }
    val riwayat = async { ambilRiwayat(7) }

    laporan.await()
    riwayat.await()

    println("Bersamaan: ${mulaiBersamaan.elapsedNow().inWholeMilliseconds} ms")

    val mulaiBerurutan = TimeSource.Monotonic.markNow()

    ambilLaporan(7)
    ambilRiwayat(7)

    println("Berurutan: ${mulaiBerurutan.elapsedNow().inWholeMilliseconds} ms")
}
