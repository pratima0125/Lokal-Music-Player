package com.example.flexibeat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.flexibeat.player.PlayerManager
import com.example.flexibeat.ui.search.SearchScreen

class MainActivity : ComponentActivity() {

    private lateinit var playerManager: PlayerManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        playerManager = PlayerManager(this)

        setContent {
            SearchScreen(
                onSongClick = { url ->
                    playerManager.play(url)
                }
            )
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        playerManager.release()
    }
}
