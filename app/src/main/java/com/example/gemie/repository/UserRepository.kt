package com.example.gemie.repository

import com.example.gemie.models.User

interface UserRepository {
    suspend fun createUser(user: User): Result<Unit>
}
