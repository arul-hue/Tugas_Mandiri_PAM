package org.example.project.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.project.model.Laporan

fun contohLaporan(id: Int): Laporan =
    daftarLaporanContoh.firstOrNull { it.id == id }
        ?: Laporan(id, "Laporan #$id", "-", null)

interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

class SumberLaporanPalsu : Sumber<Laporan> {
    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    suspend fun ambilRiwayat(id: Int): List<String> {
        delay(800)
        return listOf("Dikirim 08.10", "Diterima 08.40")
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        delay(600)
        emit(contohLaporan(id))
    }
}
