package org.example.project.ai

import io.ktor.client.HttpClient

fun buatAsisten(client: HttpClient, kunci: String): AsistenLaporan =
    if (kunci.isBlank()) AsistenPalsu() else AsistenGemini(client, kunci)
