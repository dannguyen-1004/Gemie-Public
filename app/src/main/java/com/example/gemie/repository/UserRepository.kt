package com.example.gemie.repository

import com.example.gemie.models.User

interface UserRepository {
    suspend fun createUser(user: User): Result<Unit>
    suspend fun getUser(uid: String): Result<User?>
    suspend fun updateUser(user: User): Result<Unit>
}
