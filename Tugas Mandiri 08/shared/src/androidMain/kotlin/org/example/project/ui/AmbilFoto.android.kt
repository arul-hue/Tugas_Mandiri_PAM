package org.example.project.ui

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import java.io.ByteArrayOutputStream

@Composable
actual fun rememberAmbilFoto(
    hasil: (ByteArray?) -> Unit
): () -> Unit {
    val terbaru = rememberUpdatedState(hasil)
    var ditolak by remember { mutableStateOf(false) }

    // Launcher kamera: Bitmap -> JPEG ByteArray
    val kamera = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        terbaru.value(bitmap?.keJpeg())
    }

    val izin = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { boleh ->
        ditolak = !boleh
        if (boleh) kamera.launch(null)
    }

    return {
        izin.launch(Manifest.permission.CAMERA)
    }
}

private fun Bitmap.keJpeg(): ByteArray {
    val out = ByteArrayOutputStream()
    compress(Bitmap.CompressFormat.JPEG, 85, out)
    return out.toByteArray()
}
