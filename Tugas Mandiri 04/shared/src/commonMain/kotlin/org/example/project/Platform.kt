package org.example.project

expect fun namaPlatform(): String

fun sapaan(): String = "Lapor Kampus siap pakai di ${namaPlatform()}"
