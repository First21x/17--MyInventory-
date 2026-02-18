package com.pattaradanai.myinventory

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddEditActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etPrice: EditText
    private lateinit var etQuantity: EditText
    private lateinit var btnSave: Button
    private lateinit var dbHelper: DatabaseHelper
    private var existingProduct: Product? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        dbHelper = DatabaseHelper(this)

        etName = findViewById(R.id.etProductName)
        etPrice = findViewById(R.id.etProductPrice)
        etQuantity = findViewById(R.id.etProductQuantity)
        btnSave = findViewById(R.id.btnSave)

        existingProduct = intent.getSerializableExtra("PRODUCT_DATA") as? Product

        if (existingProduct != null) {
            etName.setText(existingProduct?.name)
            etPrice.setText(existingProduct?.price.toString())
            etQuantity.setText(existingProduct?.quantity.toString())
            btnSave.text = "Update Product"
        }

        btnSave.setOnClickListener {
            saveProduct()
        }
    }

    private fun saveProduct() {
        val name = etName.text.toString().trim()
        val priceStr = etPrice.text.toString().trim()
        val quantityStr = etQuantity.text.toString().trim()

        if (name.isEmpty() || priceStr.isEmpty() || quantityStr.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceStr.toDoubleOrNull() ?: 0.0
        val quantity = quantityStr.toIntOrNull() ?: 0

        if (existingProduct == null) {
            val product = Product(name = name, price = price, quantity = quantity)
            val result = dbHelper.insertProduct(product)
            if (result > -1) {
                Toast.makeText(this, "Product added successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Error adding product", Toast.LENGTH_SHORT).show()
            }
        } else {
            val product = Product(id = existingProduct!!.id, name = name, price = price, quantity = quantity)
            val result = dbHelper.updateProduct(product)
            if (result > 0) {
                Toast.makeText(this, "Product updated successfully", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Error updating product", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
