package org.example.project.data

interface DrafLaporan {
    suspend fun ambilDraf(): PasanganDraf?
    suspend fun simpanDraf(judul: String, lokasi: String)
    suspend fun hapusDraf()
}

data class PasanganDraf(val judul: String, val lokasi: String)
