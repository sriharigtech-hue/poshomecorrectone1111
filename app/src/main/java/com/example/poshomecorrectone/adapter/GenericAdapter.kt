package com.example.poshomecorrectone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.model.Item


class GenericAdapter(
    private var items: List<Item>,
    private val clickListener: ((Item) -> Unit)? = null
) : RecyclerView.Adapter<GenericAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val categoryName: TextView = itemView.findViewById(R.id.categoryName)
        val categoryImage: ImageView = itemView.findViewById(R.id.categoryImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.categoryName.text = item.name
        holder.categoryImage.setImageResource(item.image)
        holder.itemView.setOnClickListener { clickListener?.invoke(item) }
    }

    fun updateData(newList: List<Item>) {
        items = newList
        notifyDataSetChanged()
    }
}
