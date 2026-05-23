package com.arrang.audiobookapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.arrang.audiobookapp.data.model.Audiobook
import com.arrang.audiobookapp.ui.theme.Background
import com.arrang.audiobookapp.ui.theme.DarkGray
import com.arrang.audiobookapp.ui.theme.PrimaryOrange
import com.arrang.audiobookapp.ui.theme.White

@Composable
fun HomeScreen(
    audiobooks: List<Audiobook>,
    onAudiobookClick: (Audiobook) -> Unit,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(PrimaryOrange),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Y", color = White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.size(12.dp))
                Text(
                    "Morning, Yulia",
                    style = MaterialTheme.typography.titleLarge,
                    color = White,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Row {
                IconButton(onClick = onSearchClick) {
                    Icon(Icons.Filled.Search, contentDescription = "Search", tint = White)
                }
                IconButton(onClick = onNotificationClick) {
                    Icon(Icons.Filled.Notifications, contentDescription = "Notifications", tint = White)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .height(160.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(DarkGray)
        ) {
            AsyncImage(
                model = "https://via.placeholder.com/400x160?text=Explore+Audiobooks",
                contentDescription = "Explore Audiobooks",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Explore Over 1M+\nAudiobooks", style = MaterialTheme.typography.headlineSmall, color = White, fontWeight = FontWeight.Bold)
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = PrimaryOrange),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Join Now", color = White)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Genres", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            listOf("Fiction", "Mystery", "Fantasy").forEach { genre ->
                Button(onClick = { }, colors = ButtonDefaults.buttonColors(containerColor = if (genre == "Fiction") PrimaryOrange else DarkGray), shape = RoundedCornerShape(20.dp)) {
                    Text(genre, color = White, fontSize = 12.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text("Picked For You", style = MaterialTheme.typography.titleLarge, color = White, fontWeight = FontWeight.Bold, modifier = Modifier.padding(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth().height(500.dp)
        ) {
            items(audiobooks.take(4)) { audiobook ->
                AudiobookCardItem(audiobook) { onAudiobookClick(audiobook) }
            }
        }
    }
}

@Composable
fun AudiobookCardItem(audiobook: Audiobook, onClick: () -> Unit) {
    Column(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(DarkGray).clickable(onClick = onClick)) {
        AsyncImage(
            model = audiobook.coverUrl,
            contentDescription = audiobook.title,
            modifier = Modifier.fillMaxWidth().height(180.dp),
            contentScale = ContentScale.Crop
        )
        Column(modifier = Modifier.padding(12.dp)) {
            Text(audiobook.title, style = MaterialTheme.typography.titleSmall, color = White, maxLines = 2)
            Text(audiobook.author, style = MaterialTheme.typography.bodySmall, color = com.arrang.audiobookapp.ui.theme.MediumGray)
        }
    }
}

fun Modifier.clickable(onClick: () -> Unit): Modifier = androidx.compose.foundation.clickable { onClick() }
