package com.example.linguaconnect


import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.linguaconnect.data.db.AppDatabase
import com.example.linguaconnect.data.db.Prefs
import com.example.linguaconnect.ui.auth.LoginActivity
import com.example.linguaconnect.ui.auth.RegisterActivity
import com.example.linguaconnect.ui.main.MainNavActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Инициализация базы данных
        AppDatabase.init(this)

        // Проверяем, залогинен ли пользователь
        val prefs = Prefs(this)
        val nextActivity = if (prefs.isLoggedIn()) {
            // Если есть пользователь, сразу MainNavActivity
            MainNavActivity::class.java
        } else {
            // Иначе показываем экран регистрации
            RegisterActivity::class.java
        }

        startActivity(Intent(this, nextActivity))
        finish()
    }
}
