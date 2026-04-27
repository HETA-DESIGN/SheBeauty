package com.example.shebeautyfinal

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.shebeautyfinal.databinding.ActivityPersonalDetailsBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class PersonalDetailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPersonalDetailsBinding
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().getReference("Users")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPersonalDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val user = auth.currentUser
        binding.detailEmail.setText(user?.email)

        binding.updateDetailsBtn.setOnClickListener {
            val name = binding.detailName.text.toString()
            val phone = binding.detailPhone.text.toString()
            
            if (name.isNotEmpty() && phone.isNotEmpty()) {
                val userId = user?.uid ?: return@setOnClickListener
                val updateMap = mapOf("name" to name, "phone" to phone)
                
                database.child(userId).updateChildren(updateMap).addOnCompleteListener {
                    if (it.isSuccessful) {
                        Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }

        binding.backBtn.setOnClickListener { finish() }
    }
}
