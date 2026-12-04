package org.example.project.ui

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import org.example.project.ai.AsistenLaporan
import org.example.project.ai.SaranLaporan
import org.example.project.data.DrafLaporan
import org.example.project.data.PasanganDraf
import org.example.project.data.Sumber
import org.example.project.model.Laporan

class SumberUji(
    private val daftar: List<Laporan> = emptyList()
) : Sumber<Laporan> {
    val terkirim = daftar.toMutableList()
    var gagal = false

    override suspend fun semua(): List<Laporan> = terkirim.toList()

    override suspend fun ambil(id: Int): Laporan =
        terkirim.first { it.id == id }

    override fun pantau(id: Int): Flow<Laporan> =
        flowOf(terkirim.first { it.id == id })

    override suspend fun kirim(baru: Laporan): Laporan {
        if (gagal) error("internet kampus mati")
        val hasil = baru.copy(id = terkirim.size + 1)
        terkirim += hasil
        return hasil
    }
}

class AsistenGagal : AsistenLaporan {
    override suspend fun sarankan(isi: String): Result<SaranLaporan> =
        Result.failure(IllegalStateException("kuota habis"))
}

class DrafUji(
    var isi: PasanganDraf? = null
) : DrafLaporan {
    var dihapus = false

    override suspend fun ambilDraf(): PasanganDraf? = isi

    override suspend fun simpanDraf(judul: String, lokasi: String) {
        isi = PasanganDraf(judul, lokasi)
    }

    override suspend fun hapusDraf() {
        isi = null
        dihapus = true
    }
}
