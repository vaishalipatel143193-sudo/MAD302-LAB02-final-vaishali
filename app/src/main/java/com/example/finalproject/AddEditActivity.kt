/**
 * AddEditProductActivity
 * Handles adding and editing product
 */
package com.example.finalproject

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddEditActivity : AppCompatActivity() {

    private var product: Product? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_edit)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etName = findViewById<EditText>(R.id.etName)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val etDesc = findViewById<EditText>(R.id.etDescription)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val id = intent.getIntExtra("id", -1)

        if (id != -1) {
            product = ProductRepository.productList.find { it.id == id }

            product?.let {
                etName.setText(it.name)
                etPrice.setText(it.price.toString())
                etDesc.setText(it.description)
            }
        }

        btnSave.setOnClickListener {
            val name = etName.text.toString().trim()
            val price = etPrice.text.toString().toDoubleOrNull()
            val desc = etDesc.text.toString().trim()

            // ✅ Validation
            if (name.isEmpty() || price == null) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (product == null) {
                val newId = (ProductRepository.productList.maxOfOrNull { it.id } ?: 0) + 1
                ProductRepository.productList.add(
                    Product(newId, name, price, desc)
                )
            } else {
                product?.apply {
                    this.name = name
                    this.price = price
                    this.description = desc
                }
            }

            finish()
        }
    }
}