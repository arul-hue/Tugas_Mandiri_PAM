package org.example.project.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun DaftarScreen(
    bukaDetail: (Int) -> Unit,
    bukaForm: () -> Unit,
    vm: DaftarViewModel = koinViewModel()
) {
    val laporan by vm.laporan.collectAsState()
    val pesan by vm.pesan.collectAsState()

    Column(Modifier.fillMaxWidth()) {
        pesan?.let {
            Text(
                text = it,
                color = Color.Gray,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
        LayarDaftar(
            semua = laporan,
            onPilih = { laporan -> bukaDetail(laporan.id) },
            onTambah = bukaForm
        )
    }
}
