package io.clickconsultas.clickconsultasmobileandroid.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import io.clickconsultas.clickconsultasmobileandroid.core.database.dao.UserDao
import io.clickconsultas.clickconsultasmobileandroid.core.database.entity.UserEntity

@Database(
    entities = [
        UserEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
