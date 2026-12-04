package org.example.project

import androidx.compose.ui.window.ComposeUIViewController
import org.example.project.data.DriverFactory

fun MainViewController() = ComposeUIViewController {
    App(DriverFactory())
}
