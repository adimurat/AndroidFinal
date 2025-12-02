package com.example.linguaconnect.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.linguaconnect.data.repository.Repository
import com.example.linguaconnect.data.db.entities.MessageEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel(private val repository: Repository, private val userId: String) : ViewModel() {

    val messages: StateFlow<List<MessageEntity>> = repository.getMessagesFlow(userId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun sendMessage(text: String) {
        viewModelScope.launch {
            repository.sendMessage(userId, text, sentByCurrent = true)
        }
    }
}

