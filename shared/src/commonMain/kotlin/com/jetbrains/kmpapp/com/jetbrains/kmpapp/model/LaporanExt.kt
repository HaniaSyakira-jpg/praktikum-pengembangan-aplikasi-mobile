package com.jetbrains.kmpapp.model

fun Laporan.ringkas(): String {
    return "#$id $judul, $lokasi"
}

fun Laporan.adaFoto(): Boolean {
    return !fotoUrl.isNullOrBlank()
}