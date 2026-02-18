package com.pattaradanai.myinventory

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var adapter: ProductAdapter
    private lateinit var rvProducts: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = DatabaseHelper(this)
        rvProducts = findViewById(R.id.rvProducts)
        val fabAdd: FloatingActionButton = findViewById(R.id.fabAdd)

        setupRecyclerView()

        fabAdd.setOnClickListener {
            val intent = Intent(this, AddEditActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupRecyclerView() {
        adapter = ProductAdapter(
            dbHelper.getAllProducts(),
            onEditClick = { product ->
                val intent = Intent(this, AddEditActivity::class.java)
                intent.putExtra("PRODUCT_DATA", product)
                startActivity(intent)
            },
            onDeleteClick = { product ->
                val result = dbHelper.deleteProduct(product.id)
                if (result > 0) {
                    Toast.makeText(this, "Product deleted", Toast.LENGTH_SHORT).show()
                    refreshList()
                }
            }
        )
        rvProducts.layoutManager = LinearLayoutManager(this)
        rvProducts.adapter = adapter
    }

    private fun refreshList() {
        adapter.updateData(dbHelper.getAllProducts())
    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }
}
