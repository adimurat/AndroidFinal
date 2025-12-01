package com.example.linguaconnect.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "user_accounts")
data class UserAccountEntity(
    @PrimaryKey val email: String,
    val username: String,
    val password: String
)
