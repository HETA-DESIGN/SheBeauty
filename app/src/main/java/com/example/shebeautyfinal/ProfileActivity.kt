package com.example.shebeautyfinal

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.shebeautyfinal.databinding.ActivityProfileBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        // Set current user email
        val currentUser = auth.currentUser
        binding.userEmail.text = currentUser?.email

        // --- Admin Panel Security Logic ---
        // Initially hide admin button
        binding.adminPanelBtn.visibility = View.GONE

        // Check if the logged-in user is an admin
        // You can change "admin@gmail.com" to your real admin email
        val adminEmail = "hetaramoliya@gmail.com" 
        
        if (currentUser?.email == adminEmail) {
            binding.adminPanelBtn.visibility = View.VISIBLE
        }

        // Redirect to Personal Details
        binding.personalDetailsBtn.setOnClickListener {
            val intent = Intent(this, PersonalDetailsActivity::class.java)
            startActivity(intent)
        }

        // Redirect to My Orders
        binding.myOrdersBtn.setOnClickListener {
            val intent = Intent(this, UserOrdersActivity::class.java)
            startActivity(intent)
        }

        // Admin Panel Button Click
        binding.adminPanelBtn.setOnClickListener {
            val intent = Intent(this, AdminMainActivity::class.java)
            startActivity(intent)
        }

        binding.logoutBtn.setOnClickListener {
            auth.signOut()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finishAffinity()
        }

        binding.backBtn.setOnClickListener {
             finish()
        }
    }
}
