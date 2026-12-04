package org.example.project.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.example.project.model.StatusLaporan

@Composable
fun LabelStatus(
    status: StatusLaporan,
    modifier: Modifier = Modifier
) {
    val (teks, warna) = when (status) {
        StatusLaporan.Baru -> "Baru" to Color(0xFFC9A84C)
        is StatusLaporan.Diproses -> "Diproses" to Color(0xFFDCE8F8)
        is StatusLaporan.Selesai -> "Selesai" to Color(0xFFDDF0DD)
    }
    Text(
        text = teks,
        color = Color.Black,
        fontWeight = FontWeight.Bold,
        modifier = modifier
            .background(warna, RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}
