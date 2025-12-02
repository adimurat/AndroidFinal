package com.example.linguaconnect.data.repository

import com.example.linguaconnect.data.api.ApiClient
import com.example.linguaconnect.data.db.AppDatabase
import com.example.linguaconnect.data.db.entities.UserAccountEntity
import com.example.linguaconnect.data.db.entities.UserEntity
import kotlinx.coroutines.flow.Flow

class Repository(private val db: AppDatabase) {
    private val api = ApiClient.api
    private val userDao = db.userDao()
    private val msgDao = db.messageDao()

    suspend fun loginUser(email: String, password: String) =
        db.userAccountDao().login(email, password)

    // Регистрация нового пользователя
    suspend fun registerUser(user: UserAccountEntity): Boolean {
        val existing = db.userAccountDao().getByEmail(user.email)
        return if (existing == null) {
            db.userAccountDao().insert(user)
            true
        } else {
            false
        }
    }

    suspend fun refreshUsers() {
        val resp = api.getRandomUsers(30)
        val entities = resp.results.mapIndexed { idx, u ->
            val id = (u.picture?.thumbnail ?: u.name?.first ?: "user") + idx
            UserEntity(
                id = id,
                firstName = u.name?.first,
                lastName = u.name?.last,
                avatarUrl = u.picture?.thumbnail,
                country = u.location?.country
            )
        }
        userDao.insertAll(entities)
    }

    fun getUsersFlow(): Flow<List<UserEntity>> = userDao.getUsersFlow()
    
    suspend fun getUserById(id: String) = userDao.getUserById(id)

    // Messages
    suspend fun sendMessage(userId: String, text: String, sentByCurrent: Boolean) {
        val msg = com.example.linguaconnect.data.db.entities.MessageEntity(
            userId = userId, text = text, isSentByCurrentUser = sentByCurrent
        )
        msgDao.insert(msg)
    }

    fun getMessagesFlow(userId: String) = msgDao.getMessagesFlow(userId)

    // Chats
    suspend fun getChatUserIds(): List<String> = msgDao.getChatUserIds()
    
    suspend fun getLastMessage(userId: String) = msgDao.getLastMessage(userId)
}