package com.howwefeeling.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
@Parcelize
data class Post(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String = "",
    val content: String = "",
    val author: String = "",
    val timestamp: String = System.currentTimeMillis().toString(),
    val mood: String = "",
    val moodLevel: Int? = null,  // Optional: for mood tracking
    val isPublic: Boolean = true,
    val userId: Long,
) : Parcelable
