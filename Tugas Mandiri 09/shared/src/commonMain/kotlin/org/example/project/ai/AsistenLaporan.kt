package org.example.project.ai

import kotlinx.coroutines.delay

interface AsistenLaporan {
    suspend fun sarankan(isi: String): Result<SaranLaporan>
}

class AsistenPalsu : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> = runCatching {
        delay(1000)
        SaranLaporan("AC", "GKU 1", "Sedang", "data palsu")
    }
}
