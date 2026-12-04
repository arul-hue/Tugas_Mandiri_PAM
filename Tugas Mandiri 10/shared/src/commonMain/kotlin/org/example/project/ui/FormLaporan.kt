package org.example.project.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormLaporan() {
    var judul by rememberSaveable { mutableStateOf("") }
    var lokasi by rememberSaveable { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        KolomTeks("Judul", judul) { judul = it.take(40) }
        KolomTeks("Lokasi", lokasi) { lokasi = it }
        Text("${judul.length} dari 40 karakter")
        Text("Pratinjau: $judul di $lokasi")
    }
}
