package org.example.project.ui

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.example.project.ai.AsistenPalsu
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertIs

class AsistenViewModelTest {
    @BeforeTest
    fun mulai() = Dispatchers.setMain(StandardTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun asistenGagalMenampilkanPesan() = runTest {
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()
        assertIs<AsistenUiState.Gagal>(vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest {
        val vm = AsistenViewModel(AsistenPalsu())
        vm.minta("AC di GKU 1 R201 netes ke meja")
        advanceUntilIdle()
        assertIs<AsistenUiState.Saran>(vm.ui.value)
    }
}
