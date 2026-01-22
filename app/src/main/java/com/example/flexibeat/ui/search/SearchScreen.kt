package com.example.flexibeat.ui.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.flexibeat.viewmodel.MusicViewModel

@Composable
fun SearchScreen(
    onSongClick: (String) -> Unit,
    viewModel: MusicViewModel = viewModel()
) {
    val songs by viewModel.songs.collectAsState()

    LazyColumn {
        items(songs) { song ->
            Text(
                text = song.name ?: "Unknown",
                modifier = Modifier.clickable {
                    val url = song.downloadUrl
                        .firstOrNull { it.quality == "160kbps" }
                        ?.link

                    if (url != null) {
                        onSongClick(url)
                    }
                }
            )
        }
    }
}
