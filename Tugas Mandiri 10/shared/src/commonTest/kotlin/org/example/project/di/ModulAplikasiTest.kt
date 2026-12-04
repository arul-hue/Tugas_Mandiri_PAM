package org.example.project.di

import org.example.project.ai.AsistenLaporan
import org.example.project.data.DrafLaporan
import org.example.project.data.Sumber
import org.example.project.model.Laporan
import org.example.project.ui.AsistenGagal
import org.example.project.ui.DrafUji
import org.example.project.ui.FormLaporanViewModel
import org.example.project.ui.SumberUji
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertFalse

val modulUji = module {
    single<Sumber<Laporan>> { SumberUji() }
    single<DrafLaporan> { DrafUji() }
    single<AsistenLaporan> { AsistenGagal() }
}

class ModulAplikasiTest : KoinTest {
    @BeforeTest
    fun mulai() {
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() = stopKoin()

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormLaporanViewModel>()
        assertFalse(vm.uiState.value.bisaKirim)
    }
}
