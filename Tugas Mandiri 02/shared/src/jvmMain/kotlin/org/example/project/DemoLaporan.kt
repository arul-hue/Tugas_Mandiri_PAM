package org.example.project

import kotlin.system.measureTimeMillis
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.example.project.data.SumberLaporanPalsu
import org.example.project.model.label
import org.example.project.model.ringkas
import org.example.project.data.ambilRiwayat

fun main() = runBlocking {
    val sumber = SumberLaporanPalsu()

    val waktu = measureTimeMillis {
        val laporan = async { sumber.ambil(7) }
        val riwayat = async { ambilRiwayat(7) }
        println(laporan.await().ringkas())
        println(riwayat.await())
    }
    println("Selesai dalam $waktu ms")

    println("Sebelum collect")
    sumber.pantau(7)
        .map { it.status.label() }
        .collect { println(it) }
    println("Sesudah collect")
}
