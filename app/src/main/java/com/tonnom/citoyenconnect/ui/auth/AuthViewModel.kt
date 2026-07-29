package com.tonnom.citoyenconnect.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Success(val userId: String, val email: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    var authState by mutableStateOf<AuthState>(AuthState.Idle)
        private set

    fun login(email: String, password: String) {
        authState = AuthState.Loading
        viewModelScope.launch {
            try {
                val result = firebaseAuth.signInWithEmailAndPassword(email, password).await()
                authState = AuthState.Success(result.user?.uid ?: "", result.user?.email ?: "")
            } catch (e: Exception) {
                authState = AuthState.Error(e.message ?: "Erreur de connexion")
            }
        }
    }

    fun register(email: String, password: String) {
        authState = AuthState.Loading
        viewModelScope.launch {
            try {
                val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
                authState = AuthState.Success(result.user?.uid ?: "", result.user?.email ?: "")
            } catch (e: Exception) {
                authState = AuthState.Error(e.message ?: "Erreur d'inscription")
            }
        }
    }

    fun resetState() {
        authState = AuthState.Idle
    }
}