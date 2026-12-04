package org.example.project.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.pesanUntuk
import kotlin.coroutines.cancellation.CancellationException
import org.example.project.data.Sumber
import org.example.project.model.Laporan

class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

//    fun kirim() {
//        viewModelScope.launch {
//            _uiState.update { it.copy(sedangMengirim = true) }
//            delay(800)
//        }
//    }
//}

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
