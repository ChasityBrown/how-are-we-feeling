package com.howwefeeling.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val userId: String = "",
    val username: String = "",
    val email: String = "",
    val personalityType: String = "",
    val interests: List<String> = emptyList(),
    var currentMood: String = "",
    val profilePicture: String = ""
) : Parcelable