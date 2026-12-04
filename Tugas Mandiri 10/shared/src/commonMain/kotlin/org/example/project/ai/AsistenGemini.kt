package org.example.project.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json
class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            parameter("key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
        }.body()

        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")

        Json { ignoreUnknownKeys = true }
            .decodeFromString<SaranLaporan>(teks)
    }
}
