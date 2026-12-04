package org.example.project.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.laporkampus.db.LaporKampusDb
import org.example.project.data.Sumber
import org.example.project.model.Laporan

@Composable
fun FormLaporanScreen(
    sumber: Sumber<Laporan>,
    db: LaporKampusDb,
    onKembali: () -> Unit = {},
    vm: FormLaporanViewModel = viewModel { FormLaporanViewModel(sumber, db) }
) {
    val state by vm.uiState.collectAsState()

    val ambilFoto = rememberAmbilFoto { bytes -> vm.lampirkanFoto(bytes) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        TextButton(onClick = onKembali) {
            Text("← Kembali")
        }
        Text("Laporan baru", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        KolomTeks("Judul", state.judul, vm::ubahJudul)
        KolomTeks("Lokasi", state.lokasi, vm::ubahLokasi)

        Button(onClick = ambilFoto) {
            Text("Ambil foto bukti")
        }

        if (state.foto == null) {
            Text("Tanpa foto, laporan tetap terkirim.")
        } else {
            Text("Foto bukti terlampir (${state.foto!!.size / 1024} KB)")
        }

        Button(onClick = vm::kirim, enabled = state.bisaKirim) {
            Text(if (state.sedangMengirim) "Mengirim" else "Kirim")
        }
        state.pesan?.let { Text(it) }
    }
}
