package org.example.project.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.example.project.data.DrafLaporan
import org.example.project.data.Sumber
import org.example.project.data.pesanUntuk
import org.example.project.model.Laporan
import kotlin.coroutines.cancellation.CancellationException

@OptIn(FlowPreview::class)
class FormLaporanViewModel(
    private val sumber: Sumber<Laporan>,
    private val draf: DrafLaporan
) : ViewModel() {
    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState = _uiState.asStateFlow()

    private var drafSelesai = false

    init {
        viewModelScope.launch {
            draf.ambilDraf()?.let { d ->
                _uiState.update { it.copy(judul = d.judul, lokasi = d.lokasi) }
            }
        }
        viewModelScope.launch {
            _uiState.debounce(500).collect {
                if (!drafSelesai) draf.simpanDraf(it.judul, it.lokasi)
            }
        }
    }

    fun ubahJudul(teks: String) =
        _uiState.update { it.copy(judul = teks.take(40)) }

    fun ubahLokasi(teks: String) =
        _uiState.update { it.copy(lokasi = teks) }

    fun lampirkanFoto(bytes: ByteArray?) {
        _uiState.update { it.copy(foto = bytes) }
    }

    fun kirim() {
        val s = _uiState.value
        if (!s.bisaKirim) return
        viewModelScope.launch {
            _uiState.value = s.copy(sedangMengirim = true)
            _uiState.value = try {
                sumber.kirim(s.keLaporan())
                drafSelesai = true
                draf.hapusDraf()
                FormLaporanUiState(pesan = "Laporan terkirim")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                s.copy(pesan = pesanUntuk(e))
            }
        }
    }
}
