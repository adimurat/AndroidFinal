package com.example.linguaconnect.ui.chat

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.linguaconnect.R
import com.example.linguaconnect.data.db.AppDatabase
import com.example.linguaconnect.data.repository.Repository
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class ChatActivity : AppCompatActivity() {

    private lateinit var viewModel: ChatViewModel
    private lateinit var adapter: MessageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        val recyclerView = findViewById<RecyclerView>(R.id.rvMessages)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val etMessage = findViewById<EditText>(R.id.etMessage)
        val btnSend = findViewById<ImageButton>(R.id.btnSend)

        // Получаем id пользователя из Intent
        val userId = intent.getStringExtra("USER_ID")
        if (userId.isNullOrEmpty()) {
            finish()
            return
        }

        // Инициализация базы и репозитория
        AppDatabase.init(this)
        val db = AppDatabase.get()
        val repository = Repository(db)

        // ViewModel
        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return ChatViewModel(repository, userId) as T
            }
        })[ChatViewModel::class.java]

        // Adapter
        adapter = MessageAdapter(userId)
        recyclerView.adapter = adapter

        // Collect сообщений
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.messages.collect { list ->
                    adapter.submitList(list)
                    if (list.isNotEmpty()) {
                        recyclerView.scrollToPosition(list.size - 1)
                    }
                }
            }
        }

        // Отправка сообщений
        btnSend.setOnClickListener {
            val text = etMessage.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.sendMessage(text)
                etMessage.text.clear()
            }
        }
    }
}

