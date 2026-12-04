package org.example.project.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.example.project.model.Laporan
import org.example.project.model.StatusLaporan

@Composable
fun LayarDaftar(
    semua: List<Laporan>,
    onPilih: (Laporan) -> Unit = {},
    onTambah: () -> Unit = {}
) {
    val terbaru = semua.sortedByDescending { it.id }
    val jumlahBaru = semua.count { it.status is StatusLaporan.Baru }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onTambah) {
                Icon(Icons.Default.Add, contentDescription = "Buat laporan")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
        ) {
            Column(
                modifier = Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp)
            ) {
                Text("LaporKampus", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(
                    "${semua.size} laporan aktif, $jumlahBaru baru",
                    color = Color.Gray
                )
            }
            DaftarLaporan(
                semua = terbaru.take(20),
                onPilih = onPilih,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

