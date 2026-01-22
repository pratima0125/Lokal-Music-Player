package com.example.flexibeat.data.model

data class SongDto(
    val name: String,
    val downloadUrl: List<DownloadUrlDto>
)

data class DownloadUrlDto(
    val quality: String,
    val link: String
)
