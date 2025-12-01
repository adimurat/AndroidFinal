package com.example.linguaconnect.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val firstName: String?,
    val lastName: String?,
    val avatarUrl: String?,
    val country: String?,
    val learningLanguage: String? = null
)
