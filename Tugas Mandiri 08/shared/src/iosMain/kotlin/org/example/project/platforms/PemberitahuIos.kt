package org.example.project.platforms

import platform.UserNotifications.UNAuthorizationOptionAlert
import platform.UserNotifications.UNAuthorizationOptionBadge
import platform.UserNotifications.UNAuthorizationOptionSound
import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNUserNotificationCenter
import platform.UserNotifications.UNTimeIntervalNotificationTrigger
import kotlinx.cinterop.ExperimentalForeignApi

@OptIn(ExperimentalForeignApi::class)
class PemberitahuIos : Pemberitahu {
    private var sudahMintaIzin = false

    override fun tampilkan(judul: String, isi: String) {
        val center = UNUserNotificationCenter.currentNotificationCenter()
        mintaIzinSekali(center)
        kirim(center, judul, isi)
    }

    private fun mintaIzinSekali(center: UNUserNotificationCenter) {
        if (sudahMintaIzin) return
        sudahMintaIzin = true

        center.requestAuthorizationWithOptions(
            UNAuthorizationOptionAlert or
                    UNAuthorizationOptionSound or
                    UNAuthorizationOptionBadge
        ) { _, _ ->
        }
    }

    private fun kirim(center: UNUserNotificationCenter, judul: String, isi: String) {
        val konten = UNMutableNotificationContent().apply {
            setTitle(judul)
            setBody(isi)
        }

        val pemicu = UNTimeIntervalNotificationTrigger
            .triggerWithTimeInterval(1.0, repeats = false)

        val permintaan = UNNotificationRequest.requestWithIdentifier(
            identifier = "laporan-${judul.hashCode()}",
            content = konten,
            trigger = pemicu
        )

        center.addNotificationRequest(permintaan) { _ ->
        }
    }
}
