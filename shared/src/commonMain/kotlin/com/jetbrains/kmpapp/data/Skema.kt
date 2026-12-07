package com.jetbrains.kmpapp.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

val KATEGORI = listOf(
    "AC", "Listrik", "Elektronik kelas",
    "Bangunan", "Air", "Perabot"
)

val GEDUNG = listOf(
    "GKU 1", "GKU 2", "Labtek 1",
    "Labtek 3", "Perpustakaan", "Tidak disebut"
)

val URGENSI = listOf("Rendah", "Sedang", "Tinggi")

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    @SerialName("enum")
    val pilihan: List<String>? = null,
    val required: List<String>? = null
)

val SKEMA_SARAN = Skema(
    type = "OBJECT",
    properties = mapOf(
        "kategori" to Skema("STRING", pilihan = KATEGORI),
        "gedung" to Skema("STRING", pilihan = GEDUNG),
        "urgensi" to Skema("STRING", pilihan = URGENSI),
        "alasan" to Skema("STRING")
    ),
    required = listOf("kategori", "gedung", "urgensi")
)