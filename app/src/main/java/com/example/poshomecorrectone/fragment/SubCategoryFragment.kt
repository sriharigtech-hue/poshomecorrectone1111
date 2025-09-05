package com.example.poshomecorrectone.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.adapter.SubCategoryAdapter
import com.example.poshomecorrectone.model.SubCategory
import com.google.android.material.floatingactionbutton.FloatingActionButton


class SubCategoryFragment : Fragment() {

    private lateinit var recyclerSubCategory: RecyclerView
    private lateinit var searchSubCategory: SearchView
    private lateinit var btnAddSubCategory: FloatingActionButton
    private lateinit var btnSequenceArrange: View

    private lateinit var subCategoryList: ArrayList<SubCategory>
    private lateinit var adapter: SubCategoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_sub_category, container, false)

        // Initialize views
        recyclerSubCategory = view.findViewById(R.id.recyclerSubCategory)
        searchSubCategory = view.findViewById(R.id.searchSubCategory)
        btnAddSubCategory = view.findViewById(R.id.btnAddSubCategory)
        btnSequenceArrange = view.findViewById(R.id.btnSequenceArrange)

        setupRecyclerView()
        setupSearch()
        setupButtons()

        return view
    }

    private fun setupRecyclerView() {
        subCategoryList = ArrayList()

        // Dummy data for testing
        subCategoryList.add(SubCategory(1, "Beverages"))
        subCategoryList.add(SubCategory(2, "Snacks"))
        subCategoryList.add(SubCategory(3, "Desserts"))
        subCategoryList.add(SubCategory(4, "Cold Drinks"))
        subCategoryList.add(SubCategory(5, "Fast Food"))

        adapter = SubCategoryAdapter(subCategoryList)
        recyclerSubCategory.layoutManager = LinearLayoutManager(requireContext())
        recyclerSubCategory.adapter = adapter
    }

    private fun setupSearch() {
        searchSubCategory.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterSubCategory(newText)
                return true
            }
        })
    }

    private fun filterSubCategory(query: String?) {
        val filteredList = ArrayList<SubCategory>()
        if (!query.isNullOrEmpty()) {
            for (subCategory in subCategoryList) {
                if (subCategory.name.lowercase().contains(query.lowercase())) {
                    filteredList.add(subCategory)
                }
            }
        } else {
            filteredList.addAll(subCategoryList)
        }
        adapter.updateList(filteredList)
    }

    private fun setupButtons() {
        btnAddSubCategory.setOnClickListener {
            // Handle add sub-category action
            // For demo: show toast or open dialog
        }

        btnSequenceArrange.setOnClickListener {
            // Handle sequence arrangement action
            // For demo: show toast or implement drag & drop
        }
    }
}
