package com.jetbrains.kmpapp.data

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.ServerResponseException
import kotlinx.io.IOException

fun pesanUntuk(error: Throwable): String {
    return when (error) {
        is IOException -> "Tidak dapat terhubung ke server. Periksa koneksi internet."
        is ClientRequestException -> "Permintaan tidak dapat diproses."
        is ServerResponseException -> "Server sedang bermasalah. Coba lagi nanti."
        else -> error.message ?: "Terjadi kesalahan. Silakan coba lagi."
    }
}