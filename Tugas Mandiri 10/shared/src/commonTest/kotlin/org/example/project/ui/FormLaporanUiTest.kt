package org.example.project.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class, ExperimentalCoroutinesApi::class)
class FormLaporanUiTest {
    private val sumber = SumberUji()
    private val draf = DrafUji()

    @BeforeTest
    fun mulai() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @AfterTest
    fun selesai() = Dispatchers.resetMain()

    @Test
    fun tombolKirimMatiSaatFormKosong() = runComposeUiTest {
        setContent {
            FormLaporanScreen(vm = FormLaporanViewModel(sumber, draf))
        }
        onNodeWithText("Kirim").assertIsNotEnabled()
    }

    @Test
    fun tombolKirimHidupSetelahJudulDanLokasiDiisi() = runComposeUiTest {
        setContent {
            FormLaporanScreen(vm = FormLaporanViewModel(sumber, draf))
        }
        onNodeWithText("Judul").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1 R201")
        onNodeWithText("Kirim").assertIsEnabled()
    }

    @Test
    fun kirimMenampilkanPesanTerkirim() = runComposeUiTest {
        setContent {
            FormLaporanScreen(vm = FormLaporanViewModel(sumber, draf))
        }
        onNodeWithText("Judul").performTextInput("AC mati")
        onNodeWithText("Lokasi").performTextInput("GKU 1 R201")
        onNodeWithText("Kirim").performClick()

        waitForIdle()
        onNodeWithText("Laporan terkirim").assertExists()
        assertEquals(1, sumber.terkirim.size)
    }
}
