package org.example.project.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.project.namaPlatform

@Composable
fun LayarProfil() {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Profil", style = MaterialTheme.typography.headlineMedium)
        SapaanPelapor("Mahasiswa")
        Text(
            "Platform: ${namaPlatform()}",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        HorizontalDivider()
        Text("LaporKampus", style = MaterialTheme.typography.titleMedium)
        Text(
            "Aplikasi pelaporan fasilitas kampus.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
