package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.project.data.DriverFactory

fun main() = application {
    val driverFactory = DriverFactory()
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas Mandiri",
    ) {
        App(driverFactory)
    }
}
