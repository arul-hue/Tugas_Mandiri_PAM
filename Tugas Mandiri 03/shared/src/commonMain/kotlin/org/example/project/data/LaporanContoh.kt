package org.example.project.data

import org.example.project.model.Laporan
import org.example.project.model.StatusLaporan

val daftarLaporanContoh = listOf(
    Laporan(1, "Proyektor mati", "GKU 1 R201", null),
    Laporan(2, "AC mati", "GKU 2 R305", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(3, "Keran bocor", "Perpustakaan", null, StatusLaporan.Selesai("Keran diganti")),
    Laporan(4, "Lampu berkedip", "GKU 1 R102", null),
    Laporan(5, "Papan tulis retak", "GKU 3 R401", null),
    Laporan(6, "WiFi lemah", "Gedung C lantai 2", null, StatusLaporan.Diproses("Bu Sari")),
    Laporan(7, "Kursi patah", "GKU 2 R210", null, StatusLaporan.Selesai("Kursi diganti")),
    Laporan(8, "Colokan rusak", "Lab Komputer", "colokan.jpg"),
    Laporan(9, "Toilet tersumbat", "GKU 1 lantai 1", null, StatusLaporan.Diproses("Pak Joko")),
    Laporan(10, "Pintu macet", "Aula", null, StatusLaporan.Selesai("Engsel dilumasi"))
)
