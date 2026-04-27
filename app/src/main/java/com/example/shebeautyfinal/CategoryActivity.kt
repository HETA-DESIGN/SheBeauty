package com.example.shebeautyfinal

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.shebeautyfinal.databinding.ActivityCategoryBinding
import com.google.firebase.database.*

class CategoryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCategoryBinding
    private lateinit var productAdapter: ProductAdapter
    private var productList = mutableListOf<Product>()
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = ActivityCategoryBinding.inflate(layoutInflater)
            setContentView(binding.root)

            val categoryName = intent.getStringExtra("CATEGORY_NAME") ?: "Category"
            binding.categoryTitle.text = categoryName

            database = FirebaseDatabase.getInstance().getReference("Products")

            setupRecyclerView()
            fetchCategoryProducts(categoryName)

            binding.backBtn.setOnClickListener {
                finish()
            }
        } catch (e: Exception) {
            Log.e("CategoryActivity", "Error in onCreate: ${e.message}")
            Toast.makeText(this, "App encountered a problem: ${e.message}", Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun setupRecyclerView() {
        productAdapter = ProductAdapter(productList)
        binding.categoryProductRecyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.categoryProductRecyclerView.adapter = productAdapter
    }

    private fun fetchCategoryProducts(category: String) {
        binding.progressBar.visibility = View.VISIBLE
        
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                try {
                    binding.progressBar.visibility = View.GONE
                    productList.clear()
                    for (postSnapshot in snapshot.children) {
                        val product = postSnapshot.getValue(Product::class.java)
                        if (product != null && product.category.equals(category, ignoreCase = true)) {
                            productList.add(product)
                        }
                    }

                    if (productList.isEmpty()) {
                        binding.noProductText.visibility = View.VISIBLE
                        binding.noProductText.text = "No items found in $category"
                    } else {
                        binding.noProductText.visibility = View.GONE
                    }
                    productAdapter.updateProducts(productList)
                } catch (e: Exception) {
                    Log.e("CategoryActivity", "Data parsing error: ${e.message}")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                binding.progressBar.visibility = View.GONE
                Toast.makeText(this@CategoryActivity, "Database Error", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
