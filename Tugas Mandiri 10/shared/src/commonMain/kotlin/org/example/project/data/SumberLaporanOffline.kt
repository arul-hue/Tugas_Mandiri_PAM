package org.example.project.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import io.ktor.client.utils.EmptyContent.status
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.example.project.model.Laporan
import org.example.project.model.StatusLaporan

fun org.example.project.LaporanEntity.keLaporan() = Laporan(
    id = id.toInt(),
    judul = judul,
    lokasi = lokasi,
    fotoUrl = null,
    status = when (status) {
        "Diproses" -> StatusLaporan.Diproses(petugas.orEmpty())
        "Selesai" -> StatusLaporan.Selesai(petugas.orEmpty())
        else -> StatusLaporan.Baru
    }
)

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) : Sumber<Laporan>, DrafLaporan {
    fun pantauSemua(): Flow<List<Laporan>> =
        db.laporanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { daftar -> daftar.map { it.keLaporan() } }

    override fun pantau(id: Int): Flow<Laporan> =
        db.laporanQueries.byId(id.toLong())
            .asFlow()
            .mapToOneOrNull(Dispatchers.Default)
            .map { it?.keLaporan() ?: Laporan(id, "Laporan #$id", "-", null) }

    override suspend fun semua(): List<Laporan> =
        db.laporanQueries.semua()
            .executeAsList()
            .map { it.keLaporan() }

    override suspend fun ambil(id: Int): Laporan =
        db.laporanQueries.byId(id.toLong())
            .executeAsOneOrNull()
            ?.keLaporan()
            ?: api.ambil(id).keLaporan()

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).keLaporan()

    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.laporanQueries.hapusSemua()
            dariServer.forEach {
                db.laporanQueries.simpan(
                    it.id.toLong(),
                    it.judul,
                    it.lokasi,
                    it.status,
                    it.petugas
                )
            }
        }
    }

    override suspend fun ambilDraf(): PasanganDraf? =
        db.drafQueries.ambilDraf().executeAsOneOrNull()
            ?.let { PasanganDraf(it.judul, it.lokasi) }

    override suspend fun simpanDraf(judul: String, lokasi: String) {
        db.drafQueries.simpanDraf(judul, lokasi)
    }

    override suspend fun hapusDraf() {
        db.drafQueries.hapusDraf()
    }
}

