package com.example.linguaconnect.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.linguaconnect.data.db.entities.MessageEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface MessageDao {
    @Insert
    suspend fun insert(msg: MessageEntity)

    @Query("SELECT * FROM messages WHERE userId = :userId ORDER BY timestamp ASC")
    fun getMessagesFlow(userId: String): Flow<List<MessageEntity>>
}