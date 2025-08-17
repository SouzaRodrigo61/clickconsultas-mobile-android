package io.clickconsultas.clickconsultasmobileandroid.core.di

import io.clickconsultas.clickconsultasmobileandroid.core.network.NetworkModule
import io.clickconsultas.clickconsultasmobileandroid.core.database.DatabaseModule
import io.clickconsultas.clickconsultasmobileandroid.features.auth.di.AuthModule
import io.clickconsultas.clickconsultasmobileandroid.features.home.di.HomeModule
import io.clickconsultas.clickconsultasmobileandroid.features.onboarding.di.OnboardingModule
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(
            AppModule,
            NetworkModule,
            DatabaseModule,
            AuthModule,
            HomeModule,
            OnboardingModule
        )
    }

val AppModule = org.koin.dsl.module {
    // App level dependencies will be added here
}
