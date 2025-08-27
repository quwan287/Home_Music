package com.example.demo1.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.demo1.data.model.Artist
import com.example.demo1.data.model.MusicItem
import com.example.demo1.data.repository.MusicRepository

class MusicViewModel : ViewModel() {
    private val repository = MusicRepository()

    fun getRecentlyPlayed(): List<MusicItem> = repository.getRecentlyPlayed()

    fun getFavoriteArtists(): List<Artist> = repository.getFavoriteArtists()

    fun getBigHits(): List<MusicItem> = repository.getBigHits()
}