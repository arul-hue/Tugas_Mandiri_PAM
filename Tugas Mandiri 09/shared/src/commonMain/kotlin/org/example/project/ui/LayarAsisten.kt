package org.example.project.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.ai.SaranLaporan

@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    onPakai: (SaranLaporan) -> Unit = {}
) {
    val ui by vm.ui.collectAsState()
    var deskripsi by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asisten laporan", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi kerusakan") },
            minLines = 3,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { vm.minta(deskripsi) },
            enabled = deskripsi.isNotBlank() && ui !is AsistenUiState.Memuat
        ) {
            Text(if (ui is AsistenUiState.Memuat) "Meminta saran" else "Minta saran")
        }

        when (val s = ui) {
            is AsistenUiState.Kosong ->
                Text(
                    "Tulis kerusakan apa adanya. AI hanya menyarankan.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            is AsistenUiState.Memuat ->
                CircularProgressIndicator()

            is AsistenUiState.Gagal -> {
                Text(s.pesan, color = MaterialTheme.colorScheme.error)
                OutlinedButton(onClick = { vm.minta(deskripsi) }) {
                    Text("Coba lagi")
                }
            }

            is AsistenUiState.Saran -> KartuSaran(
                saran = s.isi,
                onPakai = { onPakai(s.isi) },
                onAbaikan = { vm.abaikan() }
            )
        }
    }
}

@Composable
private fun KartuSaran(
    saran: SaranLaporan,
    onPakai: () -> Unit,
    onAbaikan: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                "Saran AI",
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            BarisSaran("Kategori", saran.kategori)
            BarisSaran("Gedung", saran.gedung)
            BarisSaran("Urgensi", saran.urgensi)
            if (saran.alasan.isNotBlank()) {
                Text(
                    saran.alasan,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = onAbaikan) { Text("Abaikan") }
                Button(onClick = onPakai) { Text("Pakai") }
            }
        }
    }
}

@Composable
private fun BarisSaran(label: String, nilai: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text("$label: ")
        Text(nilai, fontWeight = FontWeight.SemiBold)
    }
}
