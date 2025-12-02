package com.example.linguaconnect.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.linguaconnect.data.db.Prefs
import com.example.linguaconnect.data.db.entities.UserAccountEntity
import com.example.linguaconnect.data.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val repository: Repository,
    private val prefs: Prefs
) : ViewModel() {

    private val _registerState = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerState: StateFlow<RegisterState> get() = _registerState

    fun register(username: String, email: String, password: String) {
        if (username.isBlank() || email.isBlank() || password.isBlank()) {
            _registerState.value = RegisterState.Error("All fields are required")
            return
        }

        viewModelScope.launch {
            try {
                val success = repository.registerUser(
                    UserAccountEntity(email = email, username = username, password = password)
                )
                if (success) {
                    prefs.userName = username
                    _registerState.value = RegisterState.Success
                } else {
                    _registerState.value = RegisterState.Error("Email already registered")
                }
            } catch (e: Exception) {
                _registerState.value = RegisterState.Error(e.message ?: "Unknown error")
            }
        }
    }

    sealed class RegisterState {
        object Idle : RegisterState()
        object Success : RegisterState()
        data class Error(val message: String) : RegisterState()
    }
}

