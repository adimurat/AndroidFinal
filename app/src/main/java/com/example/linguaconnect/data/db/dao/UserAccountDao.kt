package com.example.linguaconnect.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.linguaconnect.data.db.entities.UserAccountEntity
@Dao
interface UserAccountDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(user: UserAccountEntity)

    @Query("SELECT * FROM user_accounts WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): UserAccountEntity?

    @Query("SELECT * FROM user_accounts WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): UserAccountEntity?
}