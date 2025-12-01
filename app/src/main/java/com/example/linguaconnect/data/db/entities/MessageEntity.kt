package com.example.linguaconnect.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: String,
    val text: String,
    val isSentByCurrentUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)
