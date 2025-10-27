package com.ayushman.animeversepro.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ayushman.animeversepro.data.local.database.dao.AnimeDao
import com.ayushman.animeversepro.data.local.database.entities.AnimeEntity

@Database(
    entities = [AnimeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AnimeDatabase : RoomDatabase() {
    abstract fun animeDao(): AnimeDao
}