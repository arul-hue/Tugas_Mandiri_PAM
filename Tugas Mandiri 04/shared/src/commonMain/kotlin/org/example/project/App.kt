package org.example.project

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import org.example.project.data.daftarLaporanContoh
import org.example.project.ui.FormLaporanScreen
import org.example.project.ui.LayarDaftar

@Composable
fun App() {
    MaterialTheme {
        var tampilForm by rememberSaveable { mutableStateOf(false) }

        if (tampilForm) {
            FormLaporanScreen(onKembali = { tampilForm = false })
        } else {
            LayarDaftar(
                semua = daftarLaporanContoh,
                onTambah = { tampilForm = true }
            )
        }
    }
}
