package com.example.linguaconnect.data.db

import android.content.Context
import android.content.SharedPreferences

class Prefs(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("lingua_prefs", Context.MODE_PRIVATE)

    var userName: String?
        get() = prefs.getString("userName", null)
        set(value) = prefs.edit().putString("userName", value).apply()

    var nativeLanguage: String?
        get() = prefs.getString("nativeLanguage", null)
        set(value) = prefs.edit().putString("nativeLanguage", value).apply()

    var learningLanguage: String?
        get() = prefs.getString("learningLanguage", null)
        set(value) = prefs.edit().putString("learningLanguage", value).apply()

    fun isLoggedIn(): Boolean = !userName.isNullOrBlank()
}