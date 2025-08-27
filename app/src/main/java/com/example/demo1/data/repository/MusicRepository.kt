package com.example.demo1.data.repository

import com.example.demo1.data.local.MockData
import com.example.demo1.data.model.Artist
import com.example.demo1.data.model.MusicItem

class MusicRepository {
    fun getRecentlyPlayed(): List<MusicItem> = MockData.getRecentlyPlayed()
    fun getFavoriteArtists(): List<Artist> = MockData.getFavoriteArtists()
    fun getBigHits(): List<MusicItem> = MockData.getBigHits()
}