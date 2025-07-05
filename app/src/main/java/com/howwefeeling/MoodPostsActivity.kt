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
                Post(1, "Celebrating Small Wins","Remember to acknowledge your daily achievements, no matter how small they seem!",
                    "MentalHealthTips", "Me","1720137600000", "Happy", true, 17),
                Post(2, "Gratitude Practice", "Share three things you're grateful for today. Gratitude can amplify happiness!", "PositiveVibes", "Me",
                     "1720137600000", "Happy", true, 17)
            )
            "sad" -> listOf(
                Post(3, "It's Okay to Feel Sad", "Sadness is a natural emotion. Allow yourself to feel it without judgment.", "EmotionalSupport", "Me",
                    "1720137600000", "Happy", true, 17),
                Post(4, "Gentle Self-Care", "Try a warm bath, your favorite tea, or calling a friend who makes you smile.", "SelfCare", "Me",
                    "1720137600000", "Happy", true, 17)
            )
            "anxious" -> listOf(
                Post(5, "Breathing Exercise", "Try the 4-7-8 technique: Inhale for 4, hold for 7, exhale for 8. Repeat 4 times.", "AnxietyHelp", "Me",
                    "1720137600000", "Happy", true, 17),
                Post(6, "Grounding Technique", "Name 5 things you can see, 4 you can touch, 3 you can hear, 2 you can smell, 1 you can taste.", "Mindfulness", "Me",
                    "1720137600000", "Happy", true, 17)
            )
            "stressed" -> listOf(
                Post(7, "Quick Stress Relief", "Take 5 minutes to step outside, stretch, or listen to calming music.", "StressManagement", "Me",
                    "1720137600000", "Happy", true, 17),
                Post(8, "Priority Setting", "Write down your tasks and focus on just the top 3 most important ones today.", "Productivity", "Me",
                    "1720137600000", "Happy", true, 17)
            )
            else -> listOf(
                Post(9, "Daily Reminder", "You are stronger than you think, and it's okay to take things one day at a time.", "Motivation", "Me",
                    "1720137600000", "Happy", true, 17)
            )
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher
        return true
    }
}