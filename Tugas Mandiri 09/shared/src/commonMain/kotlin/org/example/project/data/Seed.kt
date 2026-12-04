package org.example.project.data

import id.ac.itera.laporkampus.db.LaporKampusDb
import org.example.project.model.StatusLaporan

fun seedJikaKosong(db: LaporKampusDb) {
    if (db.laporanQueries.semua().executeAsList().isNotEmpty()) return

    daftarLaporanContoh.forEach { l ->
        val (statusTeks, petugas) = when (val s = l.status) {
            is StatusLaporan.Baru -> "Baru" to null
            is StatusLaporan.Diproses -> "Diproses" to s.petugas
            is StatusLaporan.Selesai -> "Selesai" to s.catatan
        }
        db.laporanQueries.simpan(
            l.id.toLong(),
            l.judul,
            l.lokasi,
            statusTeks,
            petugas
        )
    }
}
