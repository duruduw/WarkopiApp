package com.alif.warkopiapp

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.alif.warkopiapp.databinding.ItemCatalogBinding
import com.alif.warkopiapp.model.WarkopiModel
import com.bumptech.glide.Glide

class WarkopiAdapter(
    private val listWarkopi: List<WarkopiModel>,
    private val onItemClick: (WarkopiModel) -> Unit
) : RecyclerView.Adapter<WarkopiAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCatalogBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCatalogBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = listWarkopi[position]

        holder.binding.tvItemTitle.text = item.title
        holder.binding.tvPrice.text = "Rp ${item.price}"
        holder.binding.tvDescription.text = item.description

        Glide.with(holder.itemView.context)
            .load(item.image)
            .into(holder.binding.ivItemImage)

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = listWarkopi.size
}