package com.example.gemie.data.model

data class Gem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val locationName: String = "",
    val promotion: String = "",
    val points: Int = 1,
    val createdBy: String = "",
    val createdAt: Long = System.currentTimeMillis()
)