package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.project.data.DriverFactory
import org.example.project.platforms.PemberitahuDesktop
import java.io.File
import java.util.Properties

private fun cariFileLocalProperties(): File? {
    val kandidat = listOf(
        File("local.properties"),
        File("../local.properties"),
        File("../../local.properties"),
        File(System.getProperty("user.dir"), "local.properties"),
        File(System.getProperty("user.dir"), "../local.properties")
    )
    return kandidat.firstOrNull { it.exists() }
}

private fun kunciGemini(): String {
    System.getenv("GEMINI_API_KEY")?.takeIf { it.isNotBlank() }?.let { return it }

    val file = cariFileLocalProperties()
    println("[Gemini] local.properties ditemukan di: ${file?.absolutePath ?: "TIDAK DITEMUKAN"}")
    if (file == null) return ""

    return runCatching {
        Properties().apply { file.inputStream().use { load(it) } }
            .getProperty("GEMINI_API_KEY", "")
            .orEmpty()
    }.getOrDefault("")
}

fun main() = application {
    val driverFactory = DriverFactory()
    val kunci = kunciGemini()
    println(
        "[Gemini] kunci terbaca: " +
                if (kunci.isBlank()) "KOSONG"
                else "ada (${kunci.take(8)}..., panjang ${kunci.length})"
    )
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas Mandiri",
    ) {
        App(driverFactory, PemberitahuDesktop(), kunciGemini = kunci)
    }
}
