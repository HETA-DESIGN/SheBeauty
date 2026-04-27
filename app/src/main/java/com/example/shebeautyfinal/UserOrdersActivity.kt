package com.example.shebeautyfinal

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.shebeautyfinal.databinding.ActivityUserOrdersBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class UserOrdersActivity : AppCompatActivity() {
    private lateinit var binding: ActivityUserOrdersBinding
    private lateinit var database: DatabaseReference
    private lateinit var adapter: AdminOrderAdapter // Reusing the same adapter for consistency
    private var orderList = mutableListOf<Order>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val userId = FirebaseAuth.getInstance().currentUser?.uid ?: return
        database = FirebaseDatabase.getInstance().getReference("Orders").child(userId)

        setupRecyclerView()
        fetchMyOrders()

        binding.backBtn.setOnClickListener { finish() }
    }

    private fun setupRecyclerView() {
        adapter = AdminOrderAdapter(orderList)
        binding.userOrdersRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.userOrdersRecyclerView.adapter = adapter
    }

    private fun fetchMyOrders() {
        binding.progressBar.visibility = View.VISIBLE
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                binding.progressBar.visibility = View.GONE
                orderList.clear()
                for (orderSnapshot in snapshot.children) {
                    val order = orderSnapshot.getValue(Order::class.java)
                    order?.let { orderList.add(it) }
                }
                
                if (orderList.isEmpty()) {
                    Toast.makeText(this@UserOrdersActivity, "No orders yet", Toast.LENGTH_SHORT).show()
                }
                adapter.updateOrders(orderList)
            }

            override fun onCancelled(error: DatabaseError) {
                binding.progressBar.visibility = View.GONE
            }
        })
    }
}
