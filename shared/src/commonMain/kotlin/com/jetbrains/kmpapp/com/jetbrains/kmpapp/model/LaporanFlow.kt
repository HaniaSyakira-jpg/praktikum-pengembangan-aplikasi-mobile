
package com.jetbrains.kmpapp.model

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.collect
import kotlin.time.TimeSource

fun pantauStatus(id: Int): Flow<StatusLaporan> = flow {
    emit(StatusLaporan.Baru)
    delay(1500)

    emit(StatusLaporan.Diproses("Pak Joko"))
    delay(2000)

    emit(StatusLaporan.Selesai("Lampu proyektor diganti"))
}

suspend fun ujiCollectDuaKali() {
    val aliran = pantauStatus(7)

    val waktuPertama = TimeSource.Monotonic.markNow()

    aliran.collect {
        println("Collect 1: ${it.label()}")
    }

    println("Waktu collect 1: ${waktuPertama.elapsedNow().inWholeMilliseconds} ms")

    val waktuKedua = TimeSource.Monotonic.markNow()

    aliran.collect {
        println("Collect 2: ${it.label()}")
    }

    println("Waktu collect 2: ${waktuKedua.elapsedNow().inWholeMilliseconds} ms")
}

suspend fun ujiOperatorFlow() {
    pantauStatus(7)
        .filter { it is StatusLaporan.Baru }
        .map { it.label() }
        .collect {
            println("Status: $it")
        }
}
