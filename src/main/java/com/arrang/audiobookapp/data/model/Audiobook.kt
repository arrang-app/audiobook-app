package com.arrang.audiobookapp.data.model

import androidx.compose.runtime.Immutable

@Immutable
data class Audiobook(
    val id: String,
    val title: String,
    val author: String,
    val description: String,
    val coverUrl: String,
    val duration: Long,
    val currentPosition: Long = 0,
    val audioUrl: String,
    val genre: String,
    val narrator: String,
    val rating: Float = 4.5f,
    val totalReviews: Int = 0,
    val isFavorite: Boolean = false,
    val isBookmarked: Boolean = false
)
