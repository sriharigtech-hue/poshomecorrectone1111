package com.example.poshomecorrectone.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.model.SubCategory


class SubCategoryAdapter(private var subCategoryList: ArrayList<SubCategory>) :
    RecyclerView.Adapter<SubCategoryAdapter.SubCategoryViewHolder>() {

    class SubCategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtName: TextView = itemView.findViewById(R.id.txtSubCategoryName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SubCategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_sub_category, parent, false)
        return SubCategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: SubCategoryViewHolder, position: Int) {
        val subCategory = subCategoryList[position]
        holder.txtName.text = subCategory.name
    }

    override fun getItemCount(): Int = subCategoryList.size

    fun updateList(newList: ArrayList<SubCategory>) {
        subCategoryList = newList
        notifyDataSetChanged()
    }
}
