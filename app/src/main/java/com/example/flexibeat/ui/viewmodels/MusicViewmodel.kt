package com.example.flexibeat.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.flexibeat.data.model.SongDto
import com.example.flexibeat.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MusicViewModel : ViewModel() {

    private val repository = MusicRepository()

    private val _songs = MutableStateFlow<List<SongDto>>(emptyList())
    val songs: StateFlow<List<SongDto>> = _songs

    fun search(query: String) {
        viewModelScope.launch {
            _songs.value = repository.searchSongs(query)
        }
    }
}
