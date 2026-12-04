package org.example.project.ui

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.example.project.data.PasanganDraf
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull

class FormLaporanViewModelTest {
    private val sumber = SumberUji()
    private val draf = DrafUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun kirimBerhasilMengosongkanForm() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertEquals(1, sumber.terkirim.size)
        assertEquals("", vm.uiState.value.judul)
    }

    @Test
    fun kirimBerhasilMemberiPesanTerkirim() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertEquals("Laporan terkirim", vm.uiState.value.pesan)
    }

    @Test
    fun kirimGagalTidakMengosongkanForm() = runTest {
        sumber.gagal = true
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertEquals(0, sumber.terkirim.size)
        assertEquals("AC mati", vm.uiState.value.judul)
        assertNotNull(vm.uiState.value.pesan)
    }

    @Test
    fun judulDibatasiEmpatPuluhKarakter() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("A".repeat(60))
        advanceUntilIdle()
        assertEquals(40, vm.uiState.value.judul.length)
    }

    @Test
    fun formKosongTidakMengirimApaPun() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.kirim()
        advanceUntilIdle()
        assertEquals(0, sumber.terkirim.size)
    }

    @Test
    fun drafLamaDimuatSaatFormDibuka() = runTest {
        val drafLama = DrafUji(PasanganDraf("Lampu mati", "GKU 2 R101"))
        val vm = FormLaporanViewModel(sumber, drafLama)
        advanceUntilIdle()
        assertEquals("Lampu mati", vm.uiState.value.judul)
        assertEquals("GKU 2 R101", vm.uiState.value.lokasi)
    }

    @Test
    fun kirimBerhasilMenghapusDraf() = runTest {
        val vm = FormLaporanViewModel(sumber, draf)
        vm.ubahJudul("AC mati")
        vm.ubahLokasi("GKU 1 R201")
        vm.kirim()
        advanceUntilIdle()
        assertNull(draf.isi)
    }
}
