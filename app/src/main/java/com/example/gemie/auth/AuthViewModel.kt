package com.example.gemie.auth

import androidx.lifecycle.ViewModel
import com.example.gemie.models.User
import com.example.gemie.repository.FirestoreUserRepository
import com.example.gemie.repository.UserRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class AuthState {
    object Idle : AuthState()
    object Loading : AuthState()
    data class Authenticated(val email: String) : AuthState()
    data class Error(val message: String) : AuthState()
}

// who: ui screens
// what: holds and manages auth state
// when: observing user session status
class AuthViewModel(
    private val authRepository: AuthRepository = FirebaseAuthRepository(),
    private val userRepository: UserRepository = FirestoreUserRepository()
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Idle)
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    init {
        checkCurrentUser()
    }

    fun checkCurrentUser() {
        val user = authRepository.getCurrentUser()
        if (user != null) {
            _authState.value = AuthState.Authenticated(user.email ?: "")
        } else {
            _authState.value = AuthState.Idle
        }
    }

    fun signInWithGoogle(idToken: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.signInWithGoogle(idToken)
            result.fold(
                onSuccess = { user ->
                    _authState.value = AuthState.Authenticated(user.email ?: "")
                },
                onFailure = { e ->
                    _authState.value = AuthState.Error(e.message ?: "Google Sign-In failed")
                }
            )
        }
    }

    fun signIn(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.signIn(email, password)
            result.fold(
                onSuccess = { user ->
                    _authState.value = AuthState.Authenticated(user.email ?: "")
                },
                onFailure = { e ->
                    _authState.value = AuthState.Error(e.message ?: "Sign in failed")
                }
            )
        }
    }

    fun signUp(
        email: String,
        password: String,
        fullName: String,
        username: String,
        university: String,
        interests: List<String>
    ) {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            val result = authRepository.signUp(email, password)
            result.fold(
                onSuccess = { user ->
                    val newUser = User(
                        uid = user.uid,
                        email = email,
                        fullName = fullName,
                        username = username,
                        university = university,
                        interests = interests,
                        points = 0,
                        badges = emptyList()
                    )
                    viewModelScope.launch {
                        val dbResult = userRepository.createUser(newUser)
                        dbResult.fold(
                            onSuccess = {
                                _authState.value = AuthState.Authenticated(user.email ?: "")
                            },
                            onFailure = { e ->
                                _authState.value = AuthState.Error(e.message ?: "Failed to save user profile")
                            }
                        )
                    }
                },
                onFailure = { e ->
                    _authState.value = AuthState.Error(e.message ?: "Sign up failed")
                }
            )
        }
    }

    fun signOut() {
        authRepository.signOut()
        _authState.value = AuthState.Idle
    }

    fun resetPassword(email: String, onResult: (Boolean, String) -> Unit) {
        if (email.isBlank()) {
            onResult(false, "Please enter your email first")
            return
        }
        viewModelScope.launch {
            val result = authRepository.resetPassword(email)
            result.fold(
                onSuccess = {
                    onResult(true, "Password reset email sent")
                },
                onFailure = { e ->
                    onResult(false, e.message ?: "Failed to send reset email")
                }
            )
        }
    }
}
