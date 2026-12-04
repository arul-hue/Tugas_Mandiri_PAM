package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import org.example.project.data.daftarLaporanContoh
import org.example.project.ui.LayarDaftar

@Composable
fun App() {
    MaterialTheme {
        LayarDaftar(
            semua = daftarLaporanContoh,
            onPilih = { println("Dipilih: #${it.id}") },
            onTambah = { println("Tambah laporan") }
        )
    }
}
