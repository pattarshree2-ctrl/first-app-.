package com.aihub.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.aihub.app.data.database.entity.Bookmark
import com.aihub.app.data.database.entity.HistoryItem

@Database(entities = [Bookmark::class, HistoryItem::class], version = 1, exportSchema = false)
abstract class AIHubDatabase : RoomDatabase() {
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun historyDao(): HistoryDao

    companion object {
        @Volatile
        private var INSTANCE: AIHubDatabase? = null

        fun getDatabase(context: Context): AIHubDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AIHubDatabase::class.java,
                "aihub_database"
            ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
        }
    }
}
