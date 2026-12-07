package com.jetbrains.kmpapp.ai

import com.jetbrains.kmpapp.data.GeminiResponse
import com.jetbrains.kmpapp.data.SaranLaporan
import com.jetbrains.kmpapp.data.permintaan
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.parameter
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

const val GEMINI_MODEL = "gemini-3.8-flash"

const val URL_GEMINI =
    "https://generativelanguage.googleapis.com/v1beta/models/$GEMINI_MODEL:generateContent"

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    override suspend fun sarankan(
        isi: String
    ): Result<SaranLaporan> = try {

        require(kunci.isNotBlank()) {
            "API Key Gemini belum diatur"
        }

        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
        }.body()

        val teks = jawab.candidates
            ?.firstOrNull()
            ?.content
            ?.parts
            ?.firstOrNull()
            ?.text
            ?: error("Gemini tidak memberikan jawaban")

        Result.success(
            json.decodeFromString<SaranLaporan>(teks)
        )

    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }
}