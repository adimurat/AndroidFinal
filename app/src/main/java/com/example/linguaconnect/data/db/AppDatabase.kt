package com.example.linguaconnect.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.linguaconnect.data.db.dao.MessageDao
import com.example.linguaconnect.data.db.dao.UserAccountDao
import com.example.linguaconnect.data.db.dao.UserDao
import com.example.linguaconnect.data.db.entities.UserEntity
import com.example.linguaconnect.data.db.entities.MessageEntity
import com.example.linguaconnect.data.db.entities.UserAccountEntity


@Database(
    entities = [UserEntity::class, MessageEntity::class, UserAccountEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun messageDao(): MessageDao
    abstract fun userAccountDao(): UserAccountDao

    companion object {
        private var INSTANCE: AppDatabase? = null
        fun init(context: Context) {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "lingua_db"
                ).fallbackToDestructiveMigration().build()
            }
        }
        fun get(): AppDatabase {
            return INSTANCE ?: throw IllegalStateException(
                "Database not initialized. Call AppDatabase.init(context) first."
            )
        }
    }
}