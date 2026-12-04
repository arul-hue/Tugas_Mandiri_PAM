package org.example.project.di

import org.example.project.data.DriverFactory
import org.example.project.platforms.Pemberitahu
import org.example.project.platforms.PemberitahuDesktop
import org.koin.dsl.module

fun platformModule() = module {
    single { DriverFactory() }
    single<Pemberitahu> { PemberitahuDesktop() }
}
