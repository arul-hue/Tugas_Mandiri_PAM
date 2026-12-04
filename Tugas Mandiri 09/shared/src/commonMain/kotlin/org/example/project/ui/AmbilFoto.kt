package org.example.project.ui

import androidx.compose.runtime.Composable

@Composable
expect fun rememberAmbilFoto(
    hasil: (ByteArray?) -> Unit
): () -> Unit
