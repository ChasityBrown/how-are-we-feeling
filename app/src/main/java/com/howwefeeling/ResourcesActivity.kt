package com.howwefeeling

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.howwefeeling.databinding.ActivityResourcesBinding

class ResourcesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResourcesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResourcesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupClickListeners()
    }

    private fun setupUI() {
        supportActionBar?.title = "Mental Health Resources"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.crisisHelplineTextView.text = "Crisis Helpline: 988 (24/7 Support)"
    }

    private fun setupClickListeners() {
        binding.findTherapistButton.setOnClickListener {
            // Open psychology today or similar therapist finder
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.psychologytoday.com/us/therapists"))
            startActivity(intent)
        }

        binding.crisisHelpButton.setOnClickListener {
            // Call crisis helpline
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:988"))
            startActivity(intent)
        }

        binding.supportGroupsButton.setOnClickListener {
            // Open NAMI support groups page
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.nami.org/Support-Education/Support-Groups"))
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}