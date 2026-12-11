package uz.ttpu.composearchlab.ui.taste

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class TastePickerViewModel : ViewModel() {
    private val _state = MutableStateFlow(TastePickerState(artists = seedArtists))
    val state: StateFlow<TastePickerState> = _state.asStateFlow()

    fun onGenreClick(genre: String) {
        _state.update { state ->
            state.copy(selectedGenre = genre.takeUnless { it == state.selectedGenre })
        }
    }

    fun onArtistLikeToggled(id: Int) {
        _state.update { state ->
            val likedIds = state.likedIds
            state.copy(likedIds = if (id in likedIds) likedIds - id else likedIds + id)
        }
    }
}
