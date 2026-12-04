package org.example.project

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import org.example.project.platforms.PemberitahuAndroid

fun buatKanalNotifikasi(context: Context) {
    val kanal = NotificationChannelCompat.Builder(
        PemberitahuAndroid.KANAL_STATUS,
        NotificationManagerCompat.IMPORTANCE_DEFAULT
    ).setName("Status laporan").build()

    NotificationManagerCompat.from(context).createNotificationChannel(kanal)
}

@Composable
fun MintaIzinNotifikasi() {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return

    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { /* boleh = true/false; keduanya tidak menghentikan aplikasi */ }

    LaunchedEffect(Unit) {
        val sudah = ContextCompat.checkSelfPermission(
            context, Manifest.permission.POST_NOTIFICATIONS
        ) == PackageManager.PERMISSION_GRANTED

        if (!sudah) launcher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }
}
