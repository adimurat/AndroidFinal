package com.example.linguaconnect.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.linguaconnect.R
import com.example.linguaconnect.data.db.AppDatabase
import com.example.linguaconnect.data.db.Prefs
import com.example.linguaconnect.data.repository.Repository
import com.example.linguaconnect.ui.main.MainNavActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnLogin: Button

    private lateinit var viewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        btnLogin = findViewById(R.id.btnLogin)

        val db = AppDatabase.get()
        val repository = Repository(db)
        val prefs = Prefs(this)
        viewModel = LoginViewModel(repository, prefs)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()
            viewModel.login(email, password)
        }

        lifecycleScope.launch {
            viewModel.loginState.collectLatest { state ->
                when (state) {
                    is LoginViewModel.LoginState.Success -> {
                        startActivity(Intent(this@LoginActivity, MainNavActivity::class.java))
                        finish()
                    }
                    is LoginViewModel.LoginState.Error -> etPassword.error = state.message
                    else -> {}
                }
            }
        }
    }
}

