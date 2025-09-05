package com.example.poshomecorrectone.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.poshomecorrectone.R
import com.example.poshomecorrectone.adapter.GenericAdapter
import com.example.poshomecorrectone.repository.DataRepository


class ItemsFragment : Fragment() {

    private lateinit var centerRecyclerView: RecyclerView
    private lateinit var sidebarRecyclerView: RecyclerView
    private lateinit var adapter: GenericAdapter
    private lateinit var sidebarAdapter: GenericAdapter
    private lateinit var btnArrange: Button

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_items, container, false)

        sidebarRecyclerView = view.findViewById(R.id.serviceList)
        sidebarAdapter = GenericAdapter(DataRepository.items)
        sidebarRecyclerView.layoutManager = LinearLayoutManager(context)
        sidebarRecyclerView.adapter = sidebarAdapter

        centerRecyclerView = view.findViewById(R.id.centerRecyclerView)
        adapter = GenericAdapter(DataRepository.items)
        centerRecyclerView.layoutManager = LinearLayoutManager(context)
        centerRecyclerView.adapter = adapter

        btnArrange = view.findViewById(R.id.btnArrange)
        btnArrange.setOnClickListener {
            adapter.updateData(DataRepository.items.reversed())
        }

        return view
    }
}
