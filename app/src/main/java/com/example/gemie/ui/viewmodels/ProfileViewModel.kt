package com.example.gemie.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gemie.auth.AuthRepository
import com.example.gemie.auth.FirebaseAuthRepository
import com.example.gemie.models.User
import com.example.gemie.repository.FirestoreUserRepository
import com.example.gemie.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ProfileState {
    object Idle : ProfileState()
    object Loading : ProfileState()
    data class Success(val user: User) : ProfileState()
    data class Error(val message: String) : ProfileState()
}

class ProfileViewModel(
    private val userRepository: UserRepository = FirestoreUserRepository(),
    private val authRepository: AuthRepository = FirebaseAuthRepository()
) : ViewModel() {

    private val _profileState = MutableStateFlow<ProfileState>(ProfileState.Idle)
    val profileState: StateFlow<ProfileState> = _profileState.asStateFlow()

    init {
        loadCurrentUser()
    }

    fun loadCurrentUser() {
        val currentUser = authRepository.getCurrentUser()
        if (currentUser != null) {
            viewModelScope.launch {
                _profileState.value = ProfileState.Loading
                val result = userRepository.getUser(currentUser.uid)
                result.fold(
                    onSuccess = { user ->
                        if (user != null) {
                            _profileState.value = ProfileState.Success(user)
                        } else {
                            _profileState.value = ProfileState.Error("Profile not found")
                        }
                    },
                    onFailure = { e ->
                        _profileState.value = ProfileState.Error(e.message ?: "Failed to load profile")
                    }
                )
            }
        } else {
            _profileState.value = ProfileState.Error("Not logged in")
        }
    }

    fun updateProfile(user: User, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            _profileState.value = ProfileState.Loading
            val result = userRepository.updateUser(user)
            result.fold(
                onSuccess = {
                    _profileState.value = ProfileState.Success(user)
                    onResult(true, "Profile updated successfully")
                },
                onFailure = { e ->
                    _profileState.value = ProfileState.Error(e.message ?: "Failed to update profile")
                    onResult(false, e.message ?: "Failed to update profile")
                }
            )
        }
    }
}
