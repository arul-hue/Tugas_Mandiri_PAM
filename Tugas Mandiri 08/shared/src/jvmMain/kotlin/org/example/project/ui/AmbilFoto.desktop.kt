package org.example.project.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import java.awt.FileDialog
import java.awt.Frame
import java.io.File

@Composable
actual fun rememberAmbilFoto(
    hasil: (ByteArray?) -> Unit
): () -> Unit {
    val terbaru = rememberUpdatedState(hasil)

    return {
        val dialog = FileDialog(null as Frame?, "Pilih foto bukti", FileDialog.LOAD).apply {
            setFilenameFilter { _, name ->
                val n = name.lowercase()
                n.endsWith(".jpg") || n.endsWith(".jpeg") || n.endsWith(".png")
            }
            isVisible = true
        }

        val nama = dialog.file
        val dir = dialog.directory
        val bytes = if (nama != null && dir != null) {
            runCatching { File(dir, nama).readBytes() }.getOrNull()
        } else null

        terbaru.value(bytes)
    }
}
