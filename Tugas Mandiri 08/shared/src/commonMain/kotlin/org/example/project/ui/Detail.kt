package org.example.project.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import org.example.project.data.Sumber
import org.example.project.model.Laporan
import org.example.project.model.label
import org.example.project.platforms.Pemberitahu
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState

class DetailViewModel(
    private val id: Int,
    sumber: Sumber<Laporan>,
    private val pemberitahu: Pemberitahu
) : ViewModel() {
    val laporan: StateFlow<Laporan?> = sumber.pantau(id).stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    fun kabari(status: String) {
        pemberitahu.tampilkan("Laporan #$id", status)
    }
}

@Composable
fun LayarDetail(
    laporan: Laporan?,
    onStatusBerubah: (String) -> Unit = {},
    kembali: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = kembali) {
            Text("← Kembali")
        }

        if (laporan == null) {
            CircularProgressIndicator()
            Text("Memuat laporan...")
        } else {
            FotoLaporan(laporan)
            Text(
                text = laporan.judul,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(laporan.lokasi)
            LabelStatus(laporan.status)
            val labelStatus = laporan.status.label()
            val kirimNotif by rememberUpdatedState(onStatusBerubah)

            LaunchedEffect(laporan.id, labelStatus) {
                kirimNotif(labelStatus)
            }
            Text(
                text = laporan.status.label(),
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
