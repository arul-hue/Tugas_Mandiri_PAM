package org.example.project.ui

import androidx.compose.runtime.Composable

@Composable
actual fun rememberAmbilFoto(
    hasil: (ByteArray?) -> Unit
): () -> Unit = {
    hasil(null)
}
