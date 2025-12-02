package com.example.linguaconnect.data.model

data class ChatItem(
    val userId: String,
    val userName: String,
    val lastMessage: String?,
    val avatarUrl: String?,
    val lastMessageTimestamp: Long = 0L
)
