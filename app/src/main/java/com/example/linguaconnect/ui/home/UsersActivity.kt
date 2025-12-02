package com.example.linguaconnect.ui.home

import android.content.Intent
import android.os.Bundle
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
import com.example.linguaconnect.ui.chat.ChatActivity
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class UsersActivity : AppCompatActivity() {

    private lateinit var viewModel: UsersViewModel
    private lateinit var adapter: UsersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_users)

        val recyclerView = findViewById<RecyclerView>(R.id.rvUsers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Инициализация базы (если ещё не инициализирована)
        AppDatabase.init(this)
        val db = AppDatabase.get()
        val repository = Repository(db)

        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return UsersViewModel(repository) as T
            }
        })[UsersViewModel::class.java]

        // Adapter с кликом на пользователя
        adapter = UsersAdapter { user ->
            // открываем ChatActivity
            val intent = Intent(this, ChatActivity::class.java)
            intent.putExtra("USER_ID", user.id)
            startActivity(intent)
        }
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.users.collect { list ->
                    adapter.submitList(list)
                }
            }
        }

        viewModel.refresh()
    }
}

