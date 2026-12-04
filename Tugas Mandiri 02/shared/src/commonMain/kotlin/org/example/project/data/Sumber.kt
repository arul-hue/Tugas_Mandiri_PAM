package org.example.project.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.example.project.model.Laporan
import org.example.project.model.StatusLaporan

fun contohLaporan(id: Int): Laporan =
    Laporan(id, "Proyektor mati", "GKU 1 R201", null)

interface Sumber<T> {
    suspend fun ambil(id: Int): T
    fun pantau(id: Int): Flow<T>
}

class SumberLaporanPalsu : Sumber<Laporan> {
    override suspend fun ambil(id: Int): Laporan {
        delay(1000)
        return contohLaporan(id)
    }

    override fun pantau(id: Int): Flow<Laporan> = flow {
        emit(contohLaporan(id))
    }
}
