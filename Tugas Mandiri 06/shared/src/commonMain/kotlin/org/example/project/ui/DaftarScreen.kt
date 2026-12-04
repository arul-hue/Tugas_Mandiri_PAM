package org.example.project.ui

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue

@Composable
fun DaftarScreen(
    vm: DaftarViewModel,
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit
) {
    val state by vm.uiState.collectAsState()
    when (val s = state) {
        DaftarUiState.Memuat -> CircularProgressIndicator()
        is DaftarUiState.Berhasil ->
            LayarDaftar(
                semua = s.laporan,
                onPilih = { laporan -> bukaDetail(laporan.id) },
                onTambah = bukaForm
            )
        is DaftarUiState.Gagal -> PesanGagal(s.pesan, vm::muat)
    }
}
