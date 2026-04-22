/**
 * ProductDetailActivity
 * Displays selected product details
 */

package com.example.finalproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java

class DetailActivity : AppCompatActivity() {

    private var product: Product? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val id = intent.getIntExtra("id", -1)

        product = ProductRepository.productList.find { it.id == id }

        val tvName = findViewById<TextView>(R.id.tvName)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val tvDesc = findViewById<TextView>(R.id.tvDescription)

        val btnDelete = findViewById<Button>(R.id.btnDelete)
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        product?.let {
            tvName.text = it.name
            tvPrice.text = "₹${it.price}"
            tvDesc.text = it.description
        }

        btnDelete.setOnClickListener {
            showDeleteDialog()
        }

        btnEdit.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            intent.putExtra("id", product?.id)
            startActivity(intent)
        }
    }

    private fun showDeleteDialog() {
        AlertDialog.Builder(this)
            .setTitle("Delete")
            .setMessage("Are you sure?")
            .setPositiveButton("Yes") { _, _ ->
                product?.let {
                    ProductRepository.productList.remove(it)
                    finish()
                }
            }
            .setNegativeButton("No", null)
            .show()
    }
}