package org.example.project

import androidx.compose.ui.window.ComposeUIViewController
import org.example.project.di.platformModule

fun MainViewController() = ComposeUIViewController {
    App(platformModule())
}
