package org.example.project.model

val semuaLaporan = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC bocor", "GKU 2 R101", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Lampu kelas mati", "GKU 3 R302", null, StatusLaporan.Selesai("Sudah diganti"))
)

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Menunggu petugas"
    is StatusLaporan.Diproses -> "Ditangani $petugas"
    is StatusLaporan.Selesai -> "Selesai: $catatan"
}

fun Laporan.ringkas(): String = "#$id $judul, $lokasi"

val belumDitangani = semuaLaporan.filter {
    it.status is StatusLaporan.Baru
}

