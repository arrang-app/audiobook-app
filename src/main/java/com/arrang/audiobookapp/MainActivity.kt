package com.arrang.audiobookapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.arrang.audiobookapp.ui.screens.HomeScreen
import com.arrang.audiobookapp.ui.screens.PlayerScreen
import com.arrang.audiobookapp.ui.theme.AudiobookTheme
import com.arrang.audiobookapp.viewmodel.AudiobookViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AudiobookTheme {
                val navController = rememberNavController()
                val viewModel: AudiobookViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.fillMaxSize()
                ) {
                    composable("home") {
                        HomeScreen(
                            audiobooks = uiState.audiobooks,
                            onAudiobookClick = { audiobook ->
                                viewModel.selectAudiobook(audiobook)
                                navController.navigate("player/${audiobook.id}")
                            },
                            onSearchClick = { },
                            onNotificationClick = { }
                        )
                    }

                    composable("player/{audiobookId}") {
                        uiState.currentAudiobook?.let { audiobook ->
                            PlayerScreen(
                                audiobook = audiobook,
                                isPlaying = uiState.isPlaying,
                                currentPosition = uiState.currentPosition,
                                onBack = { navController.popBackStack() },
                                onPlayPause = { viewModel.togglePlayPause() },
                                onSkipNext = { },
                                onSkipPrevious = { }
                            )
                        }
                    }
                }
            }
        }
    }
}
