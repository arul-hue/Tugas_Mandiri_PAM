package org.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.example.project.data.DriverFactory
import org.example.project.platforms.PemberitahuAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        buatKanalNotifikasi(applicationContext)

        val driverFactory = DriverFactory(applicationContext)
        val pemberitahu = PemberitahuAndroid(applicationContext)
        setContent {
            MintaIzinNotifikasi()
            App(driverFactory, pemberitahu)
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
}
