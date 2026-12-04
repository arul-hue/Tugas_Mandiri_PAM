package org.example.project

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import org.example.project.di.platformModule

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tugas Mandiri",
    ) {
        App(platformModule())
    }
}
