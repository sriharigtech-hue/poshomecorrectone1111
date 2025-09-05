package com.example.poshomecorrectone.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.poshomecorrectone.R

import com.example.poshomecorrectone.repository.DataRepository

class AddCategoryActivity : AppCompatActivity() {
    private lateinit var etName: EditText
    private lateinit var btnSave: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_category)

        etName = findViewById(R.id.etCategoryName)
        btnSave = findViewById(R.id.btnSaveCategory)

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            if (name.isNotEmpty()) {
                DataRepository.addCategory(name)
                finish()
            } else Toast.makeText(this, "Enter category name", Toast.LENGTH_SHORT).show()
        }
    }
}
