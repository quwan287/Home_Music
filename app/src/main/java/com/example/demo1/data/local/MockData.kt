package com.example.demo1.data.local

import com.example.demo1.data.model.Artist
import com.example.demo1.data.model.ItemType
import com.example.demo1.data.model.MusicItem

object MockData {
    fun getRecentlyPlayed(): List<MusicItem> = listOf(
        MusicItem(
            id = 1,
            title = "Cody Fisher",
            artist = "Guy Hawkins",
            type = ItemType.RECENTLY_PLAYED,
            imageUrl = "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 2,
            title = "Wade Warren",
            artist = "Jerome Bell",
            type = ItemType.RECENTLY_PLAYED,
            imageUrl = "https://images.unsplash.com/photo-1511735111819-9a3f7709049c?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 3,
            title = "Jerome Bell",
            artist = "Dianne Russell",
            type = ItemType.RECENTLY_PLAYED,
            imageUrl = "https://images.unsplash.com/photo-1511379938547-c1f69419868d?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 4,
            title = "Song 4",
            artist = "Artist 4",
            type = ItemType.RECENTLY_PLAYED,
            imageUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 5,
            title = "Song 5",
            artist = "Artist 5",
            type = ItemType.RECENTLY_PLAYED,
            imageUrl = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=400&h=400&fit=crop"
        )
    )

    fun getFavoriteArtists(): List<Artist> = listOf(
        Artist(
            id = 1,
            name = "Jacob Jones",
            description = "Jenny Wilson, Marvin...",
            type = ItemType.FAVORITE_ARTIST,
            imageUrl = "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=400&h=400&fit=crop"
        ),
        Artist(
            id = 2,
            name = "Beg Hit",
            description = "Bessie Cox",
            type = ItemType.FAVORITE_ARTIST,
            imageUrl = "https://images.unsplash.com/photo-1516280440614-37939bbacd81?w=400&h=400&fit=crop"
        ),
        Artist(
            id = 3,
            name = "Artist 3",
            description = "Description 3",
            type = ItemType.FAVORITE_ARTIST,
            imageUrl = "https://images.unsplash.com/photo-1516559828984-fb3b99548b21?w=400&h=400&fit=crop"
        ),
        Artist(
            id = 4,
            name = "Artist 4",
            description = "Description 4",
            type = ItemType.FAVORITE_ARTIST,
            imageUrl = "https://images.unsplash.com/photo-1487412720507-e7ab37603c6f?w=400&h=400&fit=crop"
        ),
        Artist(
            id = 5,
            name = "Artist 5",
            description = "Description 5",
            type = ItemType.FAVORITE_ARTIST,
            imageUrl = "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=400&h=400&fit=crop"
        )
    )

    fun getBigHits(): List<MusicItem> = listOf(
        MusicItem(
            id = 1,
            title = "Lorem ipsum lorem ipsum",
            artist = "Lorem ipsum lorem ipsum",
            type = ItemType.BIG_HIT,
            imageUrl = "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 2,
            title = "Big Hit 2",
            artist = "Popular Artist 2",
            type = ItemType.BIG_HIT,
            imageUrl = "https://images.unsplash.com/photo-1502945015378-0e284ca1a5be?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 3,
            title = "Big Hit 3",
            artist = "Popular Artist 3",
            type = ItemType.BIG_HIT,
            imageUrl = "https://images.unsplash.com/photo-1511735111819-9a3f7709049c?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 4,
            title = "Big Hit 4",
            artist = "Popular Artist 4",
            type = ItemType.BIG_HIT,
            imageUrl = "https://images.unsplash.com/photo-1470225620780-dba8ba36b745?w=400&h=400&fit=crop"
        ),
        MusicItem(
            id = 5,
            title = "Big Hit 5",
            artist = "Popular Artist 5",
            type = ItemType.BIG_HIT,
            imageUrl = "https://images.unsplash.com/photo-1508700115892-45ecd05ae2ad?w=400&h=400&fit=crop"
        )
    )
}