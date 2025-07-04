package com.howwefeeling

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.howwefeeling.adapters.PostAdapter
import com.howwefeeling.databinding.ActivityMoodPostsBinding
import com.howwefeeling.models.Post

class MoodPostsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMoodPostsBinding
    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoodPostsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val selectedMood = intent.getStringExtra("selectedMood") ?: "Happy"

        setupRecyclerView()
        setupUI(selectedMood)
        loadMoodPosts(selectedMood)
    }

    private fun setupRecyclerView() {
        postAdapter = PostAdapter(emptyList())
        binding.postsRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MoodPostsActivity)
            adapter = postAdapter
        }
    }

    private fun setupUI(mood: String) {
        binding.moodTitleTextView.text = "Posts for $mood mood"
        supportActionBar?.title = "$mood Posts"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    private fun loadMoodPosts(mood: String) {
        val moodPosts = getMoodBasedPosts(mood)
        postAdapter.updatePosts(moodPosts)
    }

    private fun getMoodBasedPosts(mood: String): List<Post> {
        return when (mood.lowercase()) {
            "happy" -> listOf(
                Post("Celebrating Small Wins", "Remember to acknowledge your daily achievements, no matter how small they seem!", "MentalHealthTips"),
                Post("Gratitude Practice", "Share three things you're grateful for today. Gratitude can amplify happiness!", "PositiveVibes")
            )
            "sad" -> listOf(
                Post("It's Okay to Feel Sad", "Sadness is a natural emotion. Allow yourself to feel it without judgment.", "EmotionalSupport"),
                Post("Gentle Self-Care", "Try a warm bath, your favorite tea, or calling a friend who makes you smile.", "SelfCare")
            )
            "anxious" -> listOf(
                Post("Breathing Exercise", "Try the 4-7-8 technique: Inhale for 4, hold for 7, exhale for 8. Repeat 4 times.", "AnxietyHelp"),
                Post("Grounding Technique", "Name 5 things you can see, 4 you can touch, 3 you can hear, 2 you can smell, 1 you can taste.", "Mindfulness")
            )
            "stressed" -> listOf(
                Post("Quick Stress Relief", "Take 5 minutes to step outside, stretch, or listen to calming music.", "StressManagement"),
                Post("Priority Setting", "Write down your tasks and focus on just the top 3 most important ones today.", "Productivity")
            )
            else -> listOf(
                Post("Daily Reminder", "You are stronger than you think, and it's okay to take things one day at a time.", "Motivation")
            )
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}