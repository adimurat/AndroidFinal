package com.example.linguaconnect.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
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
import com.example.linguaconnect.ui.main.MainNavActivity
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private lateinit var viewModel: UsersViewModel
    private lateinit var adapter: UsersAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.rvUsers)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Инициализация базы (если ещё не инициализирована)
        AppDatabase.init(requireContext())
        val db = AppDatabase.get()
        val repository = Repository(db)

        viewModel = ViewModelProvider(this, object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return UsersViewModel(repository) as T
            }
        })[UsersViewModel::class.java]

        // Adapter с кликом на пользователя
        adapter = UsersAdapter { user ->
            // открываем ChatActivity через MainNavActivity
            (activity as? MainNavActivity)?.openChat(user.id)
        }
        recyclerView.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.users.collect { list ->
                    adapter.submitList(list)
                }
            }
        }

        // Загрузка пользователей с сервера
        viewModel.refresh()
    }
}

