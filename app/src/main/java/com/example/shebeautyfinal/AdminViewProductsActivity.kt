package com.example.shebeautyfinal

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shebeautyfinal.databinding.ActivityAdminViewProductsBinding
import com.google.firebase.database.*

class AdminViewProductsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminViewProductsBinding
    private lateinit var database: DatabaseReference
    private lateinit var adapter: AdminProductAdapter
    private var productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityAdminViewProductsBinding.inflate(layoutInflater)
            setContentView(binding.root)

            database = FirebaseDatabase.getInstance().getReference("Products")

            setupRecyclerView()
            fetchProducts()

            binding.backBtn.setOnClickListener {
                finish()
            }
        } catch (e: Exception) {
            Log.e("AdminViewProducts", "Error in onCreate: ${e.message}")
            Toast.makeText(this, "Critical error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun setupRecyclerView() {
        adapter = AdminProductAdapter(productList) { productId ->
            deleteProduct(productId)
        }
        binding.adminProductRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.adminProductRecyclerView.adapter = adapter
    }

    private fun fetchProducts() {
        binding.progressBar.visibility = View.VISIBLE
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                try {
                    binding.progressBar.visibility = View.GONE
                    productList.clear()
                    for (postSnapshot in snapshot.children) {
                        val product = postSnapshot.getValue(Product::class.java)
                        product?.let { productList.add(it) }
                    }
                    adapter.updateProducts(productList)
                } catch (e: Exception) {
                    Log.e("AdminViewProducts", "Error parsing data: ${e.message}")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                binding.progressBar.visibility = View.GONE
                Log.e("AdminViewProducts", "Database error: ${error.message}")
            }
        })
    }

    private fun deleteProduct(productId: String) {
        database.child(productId).removeValue().addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Product Deleted", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Failed to delete", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
