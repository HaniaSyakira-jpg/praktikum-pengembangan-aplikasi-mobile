package com.jetbrains.kmpapp.data

import kotlinx.serialization.Serializable

@Serializable
data class GeminiRequest(
    val contents: List<GeminiContent>,
    val generationConfig: GeminiGenerationConfig
)

@Serializable
data class GeminiContent(
    val parts: List<GeminiPart>
)

@Serializable
data class GeminiPart(
    val text: String
)

@Serializable
data class GeminiGenerationConfig(
    val responseMimeType: String = "application/json",
    val responseSchema: GeminiSchemaDto
)

@Serializable
data class GeminiSchemaDto(
    val type: String,
    val properties: Map<String, GeminiFieldDto>,
    val required: List<String>
)

@Serializable
data class GeminiFieldDto(
    val type: String,
    val description: String
)

@Serializable
data class GeminiResponse(
    val candidates: List<GeminiCandidate>
)

@Serializable
data class GeminiCandidate(
    val content: GeminiContent
)