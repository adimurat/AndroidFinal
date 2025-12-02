package com.example.linguaconnect.ui.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.linguaconnect.R
import com.example.linguaconnect.ui.chat.ChatActivity
import com.example.linguaconnect.ui.chats.ChatsFragment
import com.example.linguaconnect.ui.home.HomeFragment
import com.example.linguaconnect.ui.profile.ProfileFragment
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainNavActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_nav)

        // Navbar
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "LinguaConnectApp"

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigation)


        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, HomeFragment())
                .commit()
        }

        bottomNavigation.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_home -> HomeFragment()
                R.id.nav_chats -> ChatsFragment()
                R.id.nav_profile -> ProfileFragment()
                else -> return@setOnItemSelectedListener false
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit()

            true
        }
    }

    fun openChat(userId: String) {
        val intent = Intent(this, ChatActivity::class.java)
        intent.putExtra("USER_ID", userId)
        startActivity(intent)
    }
}

