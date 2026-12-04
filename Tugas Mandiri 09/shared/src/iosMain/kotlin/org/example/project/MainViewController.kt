package org.example.project

import androidx.compose.ui.window.ComposeUIViewController
import org.example.project.data.DriverFactory
import org.example.project.platforms.PemberitahuIos

fun MainViewController() = ComposeUIViewController {
    App(DriverFactory(), PemberitahuIos(), kunciGemini = "")
}
