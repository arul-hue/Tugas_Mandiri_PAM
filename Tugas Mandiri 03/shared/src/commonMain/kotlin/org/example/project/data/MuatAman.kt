package org.example.project.data

import kotlinx.coroutines.CancellationException
import org.example.project.model.ringkas

private val sumber = SumberLaporanPalsu()

suspend fun muatAman(id: Int): String =
    try {
        require(id > 0) { "id harus positif" }
        sumber.ambil(id).ringkas()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        "Gagal memuat laporan #$id"
    }
