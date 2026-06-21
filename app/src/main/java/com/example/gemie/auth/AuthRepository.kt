package com.example.gemie.auth

import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    suspend fun signInWithGoogle(idToken: String): Result<FirebaseUser>
    suspend fun signIn(email: String, password: String): Result<FirebaseUser>
    suspend fun signUp(email: String, password: String): Result<FirebaseUser>
    fun signOut()
    suspend fun resetPassword(email: String): Result<Unit>
    fun getCurrentUser(): FirebaseUser?
}
