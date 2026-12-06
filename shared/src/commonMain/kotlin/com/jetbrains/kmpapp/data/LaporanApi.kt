package com.jetbrains.kmpapp.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class LaporanApi(
    private val client: HttpClient,
    private val baseUrl: String = "http://10.0.2.2:8090"
) {
    suspend fun semua(): List<LaporanDto> {
        return client.get("$baseUrl/laporan").body()
    }

    suspend fun kirim(laporan: LaporanDto): LaporanDto {
        return client.post("$baseUrl/laporan") {
            contentType(ContentType.Application.Json)
            setBody(laporan)
        }.body()
    }
}