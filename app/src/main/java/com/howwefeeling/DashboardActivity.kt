package com.howwefeeling

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.gridlayout.widget.GridLayout
import com.howwefeeling.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    private val moods = arrayOf("Happy", "Sad", "Anxious", "Calm", "Stressed", "Excited", "Lonely", "Grateful")
    private val moodEmojis = arrayOf("😊", "😢", "😰", "😌", "😵", "🤩", "😔", "🙏")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupWelcomeMessage()
        setupMoodButtons()
        setupNavigationButtons()
    }

    private fun setupWelcomeMessage() {
        val sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE)
        val username = sharedPreferences.getString("username", "User")
        binding.welcomeTextView.text = "Welcome back, $username!"
    }

    private fun setupMoodButtons() {
        binding.moodGrid.columnCount = 2

        moods.forEachIndexed { index, mood ->
            val moodButton = Button(this).apply {
                text = "${moodEmojis[index]}\n$mood"
                textSize = 16f
                setPadding(20, 20, 20, 20)
                setOnClickListener { openMoodPosts(mood) }
            }

            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = GridLayout.LayoutParams.WRAP_CONTENT
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(10, 10, 10, 10)
            }

            moodButton.layoutParams = params
            binding.moodGrid.addView(moodButton)
        }
    }

    private fun setupNavigationButtons() {
        binding.resourcesButton.setOnClickListener {
            startActivity(Intent(this, ResourcesActivity::class.java))
        }

        binding.profileButton.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun openMoodPosts(mood: String) {
        val intent = Intent(this, MoodPostsActivity::class.java)
        intent.putExtra("selectedMood", mood)
        startActivity(intent)
    }
}