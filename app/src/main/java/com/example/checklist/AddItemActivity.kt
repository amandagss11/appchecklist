package com.example.checklist

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class AddItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val productNameEditText = findViewById<EditText>(R.id.productNameEditText)
        val quantityEditText = findViewById<EditText>(R.id.quantityEditText)
        val categorySpinner = findViewById<Spinner>(R.id.categorySpinner)
        val saveButton = findViewById<Button>(R.id.saveButton)

        // Configura o Spinner com as categorias do strings.xml
        ArrayAdapter.createFromResource(
            this,
            R.array.categories,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            categorySpinner.adapter = adapter
        }

        saveButton.setOnClickListener {
            val productName = productNameEditText.text.toString()
            val quantity = quantityEditText.text.toString().toIntOrNull() ?: 1
            val category = categorySpinner.selectedItem.toString()

            val newItem = ChecklistItem(productName = productName, quantity = quantity, category = category)
            val resultIntent = Intent()
            resultIntent.putExtra("newItem", newItem)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }
}
