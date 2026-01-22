class MusicRepository {

    suspend fun searchSongs(query: String): List<SongDto> {
        return RetrofitInstance.api.searchSongs(query).data.results
    }
}
