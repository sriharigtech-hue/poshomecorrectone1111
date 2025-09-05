package com.example.poshomecorrectone.fragment

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.adapter.GenericAdapter
import com.example.poshomecorrectone.model.Item
import com.google.android.material.floatingactionbutton.FloatingActionButton

class CategoryFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GenericAdapter
    private lateinit var btnAdd: FloatingActionButton

    private val categories = mutableListOf<Item>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_category, container, false)

        recyclerView = view.findViewById(R.id.categoryRecyclerView)
        btnAdd = view.findViewById(R.id.btnAddCategory)

        adapter = GenericAdapter(categories)
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter

        // Preload dummy data
        categories.addAll(
            listOf(
                Item(1, "Category 1", R.mipmap.ic_launcher),
                Item(2, "Category 2", R.mipmap.ic_launcher)
            )
        )
        adapter.notifyDataSetChanged()

        btnAdd.setOnClickListener {
            showAddDialog()
        }

        return view
    }

    private fun showAddDialog() {
        val dialogView = layoutInflater.inflate(R.layout.add_category_dialog, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        val etName = dialogView.findViewById<EditText>(R.id.etCategoryName)
        val btnSave = dialogView.findViewById<Button>(R.id.btnSaveCategory)

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isNotEmpty()) {
                val newItem = Item(categories.size + 1, name, R.mipmap.ic_launcher)
                categories.add(newItem)
                adapter.notifyItemInserted(categories.size - 1)
                dialog.dismiss()
            }
        }
        dialog.show()
    }
}
