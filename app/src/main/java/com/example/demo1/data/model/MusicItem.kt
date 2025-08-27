package com.example.demo1.data.model

data class MusicItem(
    val id: Int,
    val title: String,
    val artist: String,
    val type: ItemType,
    val imageUrl: String // Thêm trường imageUrl
)

enum class ItemType {
    RECENTLY_PLAYED, FAVORITE_ARTIST, BIG_HIT
}