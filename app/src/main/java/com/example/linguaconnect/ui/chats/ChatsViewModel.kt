package com.example.linguaconnect.ui.chats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.linguaconnect.data.model.ChatItem
import com.example.linguaconnect.data.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatsViewModel(private val repository: Repository) : ViewModel() {

    private val _chats = MutableStateFlow<List<ChatItem>>(emptyList())
    val chats: StateFlow<List<ChatItem>> = _chats.asStateFlow()

    init {
        loadChats()
    }

    fun refresh() {
        loadChats()
    }

    private fun loadChats() {
        viewModelScope.launch {
            try {
                val chatUserIds = repository.getChatUserIds()
                val chatItems = chatUserIds.mapNotNull { userId ->
                    val user = repository.getUserById(userId)
                    val lastMessage = repository.getLastMessage(userId)
                    
                    user?.let {
                        ChatItem(
                            userId = userId,
                            userName = "${it.firstName ?: ""} ${it.lastName ?: ""}".trim(),
                            lastMessage = lastMessage?.text,
                            avatarUrl = it.avatarUrl,
                            lastMessageTimestamp = lastMessage?.timestamp ?: 0L
                        )
                    }
                }
                // Sort by last message timestamp (most recent first)
                val sortedChats = chatItems.sortedByDescending { it.lastMessageTimestamp }
                _chats.value = sortedChats
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

