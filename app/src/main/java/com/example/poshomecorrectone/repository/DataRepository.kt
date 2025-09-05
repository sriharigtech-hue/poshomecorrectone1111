package com.example.poshomecorrectone.repository

import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.model.Item

object DataRepository {

    // Existing items
    val items = listOf(
        Item(1, "Product 1", R.mipmap.ic_launcher),
        Item(2, "Product 2", R.mipmap.ic_launcher),
        Item(3, "Product 3", R.mipmap.ic_launcher),
        Item(4, "Product 4", R.mipmap.ic_launcher),
        Item(5, "Product 5", R.mipmap.ic_launcher)
    )

    // Add a mutable list for categories
    private val categories = mutableListOf<String>()

    // Function to add a category
    fun addCategory(name: String) {
        categories.add(name)
    }

    // Optional: get all categories
    fun getCategories(): List<String> = categories
}
