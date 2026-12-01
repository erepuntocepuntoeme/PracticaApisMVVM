package com.example.practicaapismvvm.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [FavoritoEntity::class],
    version = 1,
    exportSchema = false
)
abstract class FichaCaninaDatabase : RoomDatabase() {

    abstract fun favoritoDao(): FavoritoDao

    companion object {
        @Volatile
        private var instancia: FichaCaninaDatabase? = null

        fun obtener(context: Context): FichaCaninaDatabase {
            return instancia ?: synchronized(this) {
                instancia ?: Room.databaseBuilder(
                    context.applicationContext,
                    FichaCaninaDatabase::class.java,
                    "ficha_canina.db"
                ).build().also { instancia = it }
            }
        }
    }
}