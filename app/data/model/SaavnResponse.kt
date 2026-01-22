data class SaavnResponse(
    val data: DataResponse
)

data class DataResponse(
    val results: List<SongDto>
)
