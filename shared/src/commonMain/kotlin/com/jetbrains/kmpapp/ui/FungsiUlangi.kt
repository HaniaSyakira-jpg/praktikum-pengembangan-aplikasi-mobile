package com.jetbrains.kmpapp.ui

fun ulangi(
    jumlah: Int,
    aksi: (Int) -> Unit
) {
    for (i in 1..jumlah) {
        aksi(i)
    }
}

fun contohUlangi() {
    ulangi(5) { angka ->
        println("Perulangan ke-$angka")
    }
}