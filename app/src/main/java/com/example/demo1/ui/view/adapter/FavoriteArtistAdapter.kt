package com.example.demo1.ui.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.demo1.R
import com.example.demo1.data.model.Artist
import com.squareup.picasso.Picasso

class FavoriteArtistAdapter(
    private val items: List<Artist>,
    private val onItemClick: () -> Unit
) : RecyclerView.Adapter<FavoriteArtistAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.ivArtist)
        val name: TextView = view.findViewById(R.id.tvName)
        val description: TextView = view.findViewById(R.id.tvDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorite_artist, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]

        // Sử dụng Picasso để tải ảnh
        Picasso.get()
            .load(item.imageUrl)
            .placeholder(R.drawable.placeholder_artist) // Thêm file placeholder trong drawable
            .error(R.drawable.placeholder_artist) // Thêm file error placeholder trong drawable
            .into(holder.imageView)

        holder.name.text = item.name
        holder.description.text = item.description
        holder.itemView.setOnClickListener { onItemClick() }
    }

    override fun getItemCount() = items.size
}