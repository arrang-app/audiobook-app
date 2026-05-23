package com.arrang.audiobookapp.data.repository

import com.arrang.audiobookapp.data.model.Audiobook
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class AudiobookRepository {
    private val demoAudiobooks = listOf(
        Audiobook(
            id = "1",
            title = "My Name Is Emilia Del Valle",
            author = "Isabel Allende",
            description = "A captivating tale of one woman's journey through love, loss, and self-discovery.",
            coverUrl = "https://via.placeholder.com/300x400?text=Emilia+Del+Valle",
            duration = 11340000,
            audioUrl = "",
            genre = "Fiction",
            narrator = "Isabel Allende",
            rating = 4.8f,
            totalReviews = 1250,
            isFavorite = true,
            isBookmarked = true
        ),
        Audiobook(
            id = "2",
            title = "Atmosphere",
            author = "Taylor Swift",
            description = "An immersive audio experience exploring atmospheric wonders.",
            coverUrl = "https://via.placeholder.com/300x400?text=Atmosphere",
            duration = 7200000,
            audioUrl = "",
            genre = "Science Fiction",
            narrator = "Taylor Swift",
            rating = 4.5f,
            totalReviews = 820
        ),
        Audiobook(
            id = "3",
            title = "The Edge of Honor",
            author = "Unknown",
            description = "A gripping thriller about loyalty and betrayal.",
            coverUrl = "https://via.placeholder.com/300x400?text=Edge+of+Honor",
            duration = 13500000,
            audioUrl = "",
            genre = "Mystery",
            narrator = "Unknown",
            rating = 4.3f,
            totalReviews = 650
        ),
        Audiobook(
            id = "4",
            title = "The Midnight Library",
            author = "Matt Haig",
            description = "Explore infinite possibilities in this thought-provoking fantasy.",
            coverUrl = "https://via.placeholder.com/300x400?text=Midnight+Library",
            duration = 12600000,
            audioUrl = "",
            genre = "Fantasy",
            narrator = "Matt Haig",
            rating = 4.7f,
            totalReviews = 2100,
            isFavorite = true
        ),
        Audiobook(
            id = "5",
            title = "Educated",
            author = "Tara Westover",
            description = "A memoir of a woman who leaves her survivalist family to pursue education.",
            coverUrl = "https://via.placeholder.com/300x400?text=Educated",
            duration = 18000000,
            audioUrl = "",
            genre = "Biography",
            narrator = "Tara Westover",
            rating = 4.9f,
            totalReviews = 3500,
            isBookmarked = true
        )
    )

    fun getAllAudiobooks(): Flow<List<Audiobook>> = flowOf(demoAudiobooks)

    fun getAudiobookById(id: String): Flow<Audiobook?> =
        flowOf(demoAudiobooks.find { it.id == id })

    fun getFavoriteAudiobooks(): Flow<List<Audiobook>> =
        flowOf(demoAudiobooks.filter { it.isFavorite })

    fun searchAudiobooks(query: String): Flow<List<Audiobook>> =
        flowOf(
            demoAudiobooks.filter {
                it.title.contains(query, ignoreCase = true) ||
                        it.author.contains(query, ignoreCase = true)
            }
        )
}
