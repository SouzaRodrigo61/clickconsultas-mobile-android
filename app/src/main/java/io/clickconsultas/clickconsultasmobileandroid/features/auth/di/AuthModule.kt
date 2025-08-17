package io.clickconsultas.clickconsultasmobileandroid.features.auth.di

import io.clickconsultas.clickconsultasmobileandroid.features.auth.ui.AuthViewModel
import org.koin.dsl.module

val AuthModule = module {
    factory { AuthViewModel() }
}
