package org.example.project.platforms

import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class PemberitahuAndroid(
    private val context: Context
) : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        val nm = NotificationManagerCompat.from(context)
        if (!nm.areNotificationsEnabled()) return

        val notif = NotificationCompat.Builder(context, KANAL_STATUS)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(judul)
            .setContentText(isi)
            .build()

        nm.notify(judul.hashCode(), notif)
    }

    companion object {
        const val KANAL_STATUS = "status"
    }
}
