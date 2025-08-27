package com.example.demo1.data.model

data class Artist(
    val id: Int,
    val name: String,
    val description: String,
    val type: ItemType,
    val imageUrl: String // Thêm trường imageUrl
)