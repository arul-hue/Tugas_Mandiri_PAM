package org.example.project.di

import android.content.Context
import org.example.project.data.DriverFactory
import org.example.project.platforms.Pemberitahu
import org.example.project.platforms.PemberitahuAndroid
import org.koin.dsl.module

fun platformModule(context: Context) = module {
    single { DriverFactory(context) }
    single<Pemberitahu> { PemberitahuAndroid(context) }
}
