package org.example.project.ui

import org.example.project.model.Laporan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(
        val laporan: List<Laporan>
    ) : DaftarUiState
    data class Gagal(
        val pesan: String
    ) : DaftarUiState
}
