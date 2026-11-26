package com.ikmal.bukuku.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Buku::class], version = 1, exportSchema = false)
abstract class BukuDatabase : RoomDatabase() {
    abstract fun bukuDao(): BukuDao

    companion object {
        @Volatile
        private var instance: BukuDatabase? = null

        fun dapatkan(context: Context): BukuDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    BukuDatabase::class.java,
                    "bukuku.db"
                ).build().also { instance = it }
            }
    }
}
