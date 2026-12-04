package org.example.project.di

import id.ac.itera.laporkampus.db.LaporKampusDb
import org.example.project.ai.AsistenLaporan
import org.example.project.ai.AsistenPalsu
import org.example.project.data.DrafLaporan
import org.example.project.data.DriverFactory
import org.example.project.data.LaporanApi
import org.example.project.data.Sumber
import org.example.project.data.SumberLaporanOffline
import org.example.project.data.buatClient
import org.example.project.model.Laporan
import org.example.project.ui.AsistenViewModel
import org.example.project.ui.DaftarViewModel
import org.example.project.ui.DetailViewModel
import org.example.project.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val dataModule = module {
    single { buatClient() }
    single { LaporKampusDb(get<DriverFactory>().createDriver()) }
    single { LaporanApi(get()) }

    single { SumberLaporanOffline(get(), get()) }
    single<Sumber<Laporan>> { get<SumberLaporanOffline>() }
    single<DrafLaporan> { get<SumberLaporanOffline>() }

    single<AsistenLaporan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { DaftarViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get(), get()) }
}
