package uz.ttpu.composearchlab.ui.taste

const val REQUIRED_LIKES = 3

data class Artist(val id: Int, val name: String, val genre: String)

val seedArtists = listOf(
    Artist(1, "Nilufar Skye", "Pop"),
    Artist(2, "Amir Neon", "Pop"),
    Artist(3, "Zarina Bloom", "Pop"),
    Artist(4, "Iron Caravan", "Rock"),
    Artist(5, "Qora Tun", "Rock"),
    Artist(6, "Steel Orchard", "Rock"),
    Artist(7, "Midnight Samarkand", "Jazz"),
    Artist(8, "Blue Registan", "Jazz"),
    Artist(9, "Saida Quartet", "Jazz"),
    Artist(10, "Silk Road Duo", "Folk"),
    Artist(11, "Navruz Ensemble", "Folk"),
    Artist(12, "Chor Minor", "Folk"),
)

// A read-only set keeps the UI from changing likes directly. Copying the state
// publishes one complete snapshot without mutating values another reader holds.
data class TastePickerState(
    val artists: List<Artist>,
    val selectedGenre: String? = null,
    val likedIds: Set<Int> = emptySet(),
) {
    val genres: List<String> get() = artists.map(Artist::genre).distinct()
    val visibleArtists: List<Artist>
        get() = selectedGenre?.let { genre -> artists.filter { it.genre == genre } } ?: artists
    val likedCount: Int get() = likedIds.size
    val canContinue: Boolean get() = likedCount >= REQUIRED_LIKES
}
