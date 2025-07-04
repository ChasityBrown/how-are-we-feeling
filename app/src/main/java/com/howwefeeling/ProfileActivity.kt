package com.howwefeeling

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.howwefeeling.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        loadUserData()
        setupClickListeners()
    }

    private fun setupUI() {
        supportActionBar?.title = "Profile"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadUserData() {
        val sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)

        binding.apply {
            usernameTextView.text = sharedPreferences.getString("username", "")
            emailTextView.text = sharedPreferences.getString("email", "")
            personalityTextView.text = sharedPreferences.getString("personalityType", "")
        }
    }

    private fun setupClickListeners() {
        binding.logoutButton.setOnClickListener {
            logout()
        }

        binding.editProfileButton.setOnClickListener {
            // TODO: Implement edit profile functionality
        }
    }

    private fun logout() {
        val sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        with(sharedPreferences.edit()) {
            putBoolean("isLoggedIn", false)
            apply()
        }

        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}