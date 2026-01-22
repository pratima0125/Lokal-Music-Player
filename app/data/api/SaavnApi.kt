package com.example.flexibeat.data.api

import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Path

interface SaavnApi {

    @GET("search/songs")
    suspend fun searchSongs(
        @Query("query") query: String
    ): SaavnResponse

    @GET("songs/{id}")
    suspend fun getSong(
        @Path("id") id: String
    ): SongDetailResponse
}
