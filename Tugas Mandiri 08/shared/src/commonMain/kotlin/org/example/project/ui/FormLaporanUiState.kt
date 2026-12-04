package org.example.project.ui

import org.example.project.model.Laporan

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val prioritas: Int = 3,
    val foto: ByteArray? = null,
    val sedangMengirim: Boolean = false,
    val pesan: String? = null
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangMengirim
}

fun FormLaporanUiState.keLaporan() = Laporan(
    id = 0,
    judul = judul.trim(),
    lokasi = lokasi.trim(),
    fotoUrl = if (foto != null) "lokal://foto-bukti.jpg" else null
)
