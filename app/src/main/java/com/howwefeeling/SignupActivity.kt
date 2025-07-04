package com.howwefeeling

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.howwefeeling.databinding.ActivitySignupBinding
import com.howwefeeling.models.User

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupPersonalitySpinner()
        setupClickListeners()
    }

    private fun setupPersonalitySpinner() {
        val personalityTypes = arrayOf(
            "Select Personality Type",
            "Introverted - Thoughtful",
            "Extroverted - Social",
            "Analytical - Logical",
            "Creative - Artistic",
            "Empathetic - Caring",
            "Adventurous - Bold",
            "Calm - Peaceful",
            "Ambitious - Driven"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, personalityTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.personalitySpinner.adapter = adapter
    }

    private fun setupClickListeners() {
        binding.signupButton.setOnClickListener {
            handleSignup()
        }

        binding.loginButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }

    private fun handleSignup() {
        val username = binding.usernameEditText.text.toString().trim()
        val email = binding.emailEditText.text.toString().trim()
        val password = binding.passwordEditText.text.toString().trim()
        val personality = binding.personalitySpinner.selectedItem.toString()

        if (validateInput(username, email, password, personality)) {
            // Create user profile
            val user = User(
                userId = generateUserId(),
                username = username,
                email = email,
                personalityType = personality
            )

            saveUserData(user, password)

            Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }
    }

    private fun validateInput(username: String, email: String, password: String, personality: String): Boolean {
        when {
            username.isEmpty() -> {
                binding.usernameEditText.error = "Username is required"
                return false
            }
            email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.emailEditText.error = "Valid email is required"
                return false
            }
            password.length < 6 -> {
                binding.passwordEditText.error = "Password must be at least 6 characters"
                return false
            }
            personality == "Select Personality Type" -> {
                Toast.makeText(this, "Please select a personality type", Toast.LENGTH_SHORT).show()
                return false
            }
        }
        return true
    }

    private fun generateUserId(): String = "user_${System.currentTimeMillis()}"

    private fun saveUserData(user: User, password: String) {
        val sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        with(sharedPreferences.edit()) {
            putString("userId", user.userId)
            putString("username", user.username)
            putString("email", user.email)
            putString("personalityType", user.personalityType)
            putString("password", password) // In production, hash this!
            putBoolean("isLoggedIn", true)
            apply()
        }
    }
}