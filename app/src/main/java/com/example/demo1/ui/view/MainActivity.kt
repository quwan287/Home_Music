package com.example.demo1.ui.view

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.demo1.R
import com.example.demo1.ui.view.adapter.FavoriteArtistAdapter
import com.example.demo1.ui.view.adapter.RecentlyPlayedAdapter
import com.example.demo1.ui.viewmodel.MusicViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.squareup.picasso.Picasso

class MainActivity : AppCompatActivity() {
    private val viewModel: MusicViewModel by viewModels()

    private lateinit var recentlyPlayedAdapter: RecentlyPlayedAdapter
    private lateinit var favoriteArtistAdapter: FavoriteArtistAdapter
    private lateinit var bigHitsAdapter: RecentlyPlayedAdapter
    private lateinit var rvRecentlyPlayed: RecyclerView
    private lateinit var rvFavoriteArtists: RecyclerView
    private lateinit var rvBigHits: RecyclerView
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        rvRecentlyPlayed = findViewById(R.id.rvRecentlyPlayed)
        rvFavoriteArtists = findViewById(R.id.rvFavoriteArtists)
        rvBigHits = findViewById(R.id.rvBigHits)
        bottomNav = findViewById(R.id.bottomNav)

        setupToolbar(toolbar)
        setupBottomNav()
        setupAdapters()
        loadData()
        displaySampleTrack()
    }

    private fun setupToolbar(toolbar: Toolbar) {
        setSupportActionBar(toolbar)

        // Setup custom buttons
        val btnSearch = findViewById<ImageButton>(R.id.btnSearch)
        val btnNotification = findViewById<ImageButton>(R.id.btnNotification)

        btnSearch.setOnClickListener {
            showDevelopmentAlert("Tìm kiếm đang phát triển")
        }

        btnNotification.setOnClickListener {
            showDevelopmentAlert("Thông báo đang phát triển")
        }
    }

    private fun setupBottomNav() {
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    showDevelopmentAlert("Trang chủ")
                    true
                }
                R.id.nav_search -> {
                    showDevelopmentAlert("Tìm kiếm")
                    true
                }
                R.id.nav_playlist -> {
                    showDevelopmentAlert("Playlist")
                    true
                }
                else -> false
            }
        }
    }

    private fun setupAdapters() {
        rvRecentlyPlayed.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvFavoriteArtists.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvBigHits.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
    }

    private fun loadData() {
        val recentlyPlayedItems = viewModel.getRecentlyPlayed()
        val favoriteArtists = viewModel.getFavoriteArtists()
        val bigHitsItems = viewModel.getBigHits()

        recentlyPlayedAdapter = RecentlyPlayedAdapter(recentlyPlayedItems) {
            showDevelopmentAlert("Đang phát: ${title}")
        }
        rvRecentlyPlayed.adapter = recentlyPlayedAdapter

        favoriteArtistAdapter = FavoriteArtistAdapter(favoriteArtists) {
            showDevelopmentAlert("Chức năng đang phát triển")
        }
        rvFavoriteArtists.adapter = favoriteArtistAdapter

        bigHitsAdapter = RecentlyPlayedAdapter(bigHitsItems) {
            showDevelopmentAlert("Big Hit: ${title}")
        }
        rvBigHits.adapter = bigHitsAdapter
    }

    private fun displaySampleTrack() {
        val firstTrack = viewModel.getRecentlyPlayed().firstOrNull()
        if (firstTrack != null) {
            val ivNowPlayingCover = findViewById<android.widget.ImageView>(R.id.ivNowPlayingCover)
            val tvNowPlayingTitle = findViewById<android.widget.TextView>(R.id.tvNowPlayingTitle)
            val tvNowPlayingArtist = findViewById<android.widget.TextView>(R.id.tvNowPlayingArtist)

            tvNowPlayingTitle.text = firstTrack.title
            tvNowPlayingArtist.text = firstTrack.artist

            Picasso.get()
                .load(firstTrack.imageUrl)
                .placeholder(R.drawable.placeholder_music)
                .error(R.drawable.placeholder_music)
                .into(ivNowPlayingCover)
        }
    }

    private fun showDevelopmentAlert(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Thông báo")
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}