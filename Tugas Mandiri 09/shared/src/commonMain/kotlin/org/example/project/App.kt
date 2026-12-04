package org.example.project

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.db.LaporKampusDb
import org.example.project.ai.buatAsisten
import org.example.project.data.DriverFactory
import org.example.project.data.LaporanApi
import org.example.project.data.SumberLaporanOffline
import org.example.project.data.buatClient
import org.example.project.data.seedJikaKosong
import org.example.project.nav.RuteAsisten
import org.example.project.nav.RuteBeranda
import org.example.project.nav.RuteDetail
import org.example.project.nav.RuteForm
import org.example.project.nav.RuteProfil
import org.example.project.nav.pindahTab
import org.example.project.platforms.Pemberitahu
import org.example.project.ui.AsistenViewModel
import org.example.project.ui.DaftarScreen
import org.example.project.ui.DaftarViewModel
import org.example.project.ui.DetailViewModel
import org.example.project.ui.FormLaporanScreen
import org.example.project.ui.LayarAsisten
import org.example.project.ui.LayarDetail
import org.example.project.ui.LayarProfil

private data class Tab(
    val label: String,
    val rute: Any,
    val ikon: ImageVector
)

private val daftarTab = listOf(
    Tab("Beranda", RuteBeranda, Icons.Default.Home),
    Tab("Asisten", RuteAsisten, Icons.Default.AutoAwesome),
    Tab("Profil", RuteProfil, Icons.Default.Person)
)

@Composable
fun App(
    driverFactory: DriverFactory,
    pemberitahu: Pemberitahu,
    kunciGemini: String = ""
) {
    MaterialTheme {
        val nav = rememberNavController()
        val db = remember { LaporKampusDb(driverFactory.createDriver()).also { seedJikaKosong(it) } }
        val client = remember { buatClient() }
        val sumber = remember { SumberLaporanOffline(db, LaporanApi(client)) }
        val asisten = remember { buatAsisten(client, kunciGemini) }
        val entry by nav.currentBackStackEntryAsState()

        Scaffold(
            bottomBar = {
                NavigationBar {
                    daftarTab.forEach { tab ->
                        NavigationBarItem(
                            selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = { pindahTab(nav, tab.rute) },
                            icon = { Icon(tab.ikon, contentDescription = null) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = RuteBeranda,
                modifier = Modifier.padding(padding)
            ) {
                composable<RuteBeranda> {
                    val vm = viewModel { DaftarViewModel(sumber) }
                    DaftarScreen(
                        vm = vm,
                        bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                        bukaForm = { nav.navigate(RuteForm) }
                    )
                }

                composable<RuteDetail> { backStackEntry ->
                    val rute: RuteDetail = backStackEntry.toRoute()
                    val vm = viewModel { DetailViewModel(rute.id, sumber, pemberitahu) }
                    val laporan by vm.laporan.collectAsState()
                    LayarDetail(
                        laporan = laporan,
                        onStatusBerubah = vm::kabari,
                        kembali = { nav.popBackStack() }
                    )
                }

                composable<RuteForm> {
                    FormLaporanScreen(
                        sumber = sumber,
                        db = db,
                        onKembali = { nav.popBackStack() }
                    )
                }

                composable<RuteAsisten> {
                    val vm = viewModel { AsistenViewModel(asisten) }
                    LayarAsisten(
                        vm = vm,
                        onPakai = { saran ->
                            db.drafQueries.simpanDraf(
                                "${saran.kategori} - ${saran.gedung}",
                                saran.gedung
                            )
                            nav.navigate(RuteForm)
                        }
                    )
                }

                composable<RuteProfil> {
                    LayarProfil()
                }
            }
        }
    }
}
