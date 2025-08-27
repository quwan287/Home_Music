package com.example.demo1.ui.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.demo1.R
import com.example.demo1.data.model.MusicItem
import com.squareup.picasso.Picasso

class RecentlyPlayedAdapter(
    private val items: List<MusicItem>,
    private val onItemClick: () -> Unit
) : RecyclerView.Adapter<RecentlyPlayedAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.ivCover)
        val title: TextView = view.findViewById(R.id.tvTitle)
        val artist: TextView = view.findViewById(R.id.tvArtist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_recently_played, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        // Sử dụng Picasso để tải ảnh
        Picasso.get()
            .load(item.imageUrl)
            .placeholder(R.drawable.placeholder_music) // Thêm file placeholder trong drawable
            .error(R.drawable.placeholder_music) // Thêm file error placeholder trong drawable
            .into(holder.imageView)

        holder.title.text = item.title
        holder.artist.text = item.artist
        holder.itemView.setOnClickListener { onItemClick() }
    }

    override fun getItemCount() = items.size
}