package org.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.example.project.data.DriverFactory
import org.example.project.platforms.PemberitahuAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        buatKanalNotifikasi(applicationContext)

        val driverFactory = DriverFactory(applicationContext)
        val pemberitahu = PemberitahuAndroid(applicationContext)
        val kunci = BuildConfig.GEMINI_API_KEY

        setContent {
            MintaIzinNotifikasi()
            App(driverFactory, pemberitahu, kunciGemini = kunci)
        }
    }
}
