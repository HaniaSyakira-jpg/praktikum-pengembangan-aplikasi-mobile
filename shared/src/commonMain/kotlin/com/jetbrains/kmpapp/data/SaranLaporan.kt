package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class SaranLaporan(
    val judul: String,
    val lokasi: String,
    val kategori: String,
    val urgensi: String,
    val deskripsi: String
)
