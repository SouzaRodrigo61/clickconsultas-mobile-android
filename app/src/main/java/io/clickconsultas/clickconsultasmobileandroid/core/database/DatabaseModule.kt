package io.clickconsultas.clickconsultasmobileandroid.core.database

import androidx.room.Room
import io.clickconsultas.clickconsultasmobileandroid.core.database.AppDatabase

val DatabaseModule = org.koin.dsl.module {
    single {
        Room.databaseBuilder(
            get(),
            AppDatabase::class.java,
            "clickconsultas_database"
        ).build()
    }
    
    single { get<AppDatabase>().userDao() }
    // Add other DAOs here as needed
}
