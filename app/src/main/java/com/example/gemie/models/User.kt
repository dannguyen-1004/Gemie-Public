package com.example.gemie.models

data class User(
    val uid: String = "",
    val email: String = "",
    val fullName: String = "",
    val username: String = "",
    val university: String = "",
    val interests: List<String> = emptyList(),
    val points: Int = 0,
    val badges: List<String> = emptyList()
)
