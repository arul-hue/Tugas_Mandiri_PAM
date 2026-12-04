package org.example.project.platforms

class PemberitahuDesktop : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) =
        println("[Notifikasi] $judul: $isi")
}
