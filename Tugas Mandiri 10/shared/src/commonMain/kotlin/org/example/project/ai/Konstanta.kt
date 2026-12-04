package org.example.project.ai

val GEDUNG = listOf(
    "GKU 1", "GKU 2", "GKU 3",
    "Labtek 1", "Labtek 2", "Labtek 3",
    "Perpustakaan", "Aula", "Gedung C"
)

val KATEGORI = listOf(
    "AC", "Listrik", "Air", "Bangunan",
    "Kebersihan", "Jaringan", "Lainnya"
)

val URGENSI = listOf("Rendah", "Sedang", "Tinggi")

const val GEMINI_MODEL = "gemini-3.5-flash-lite"

const val URL_GEMINI =
    "https://generativelanguage.googleapis.com/v1beta/models/$GEMINI_MODEL:generateContent"
