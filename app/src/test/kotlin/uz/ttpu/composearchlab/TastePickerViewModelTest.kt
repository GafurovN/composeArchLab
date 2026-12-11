package uz.ttpu.composearchlab

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import uz.ttpu.composearchlab.ui.taste.TastePickerViewModel

class TastePickerViewModelTest {
    @Test
    fun toggling_like_adds_then_removes_artist() {
        val viewModel = TastePickerViewModel()

        viewModel.onArtistLikeToggled(1)
        assertEquals(setOf(1), viewModel.state.value.likedIds)
        viewModel.onArtistLikeToggled(1)
        assertTrue(viewModel.state.value.likedIds.isEmpty())
    }

    @Test
    fun continue_is_enabled_only_after_three_likes() {
        val viewModel = TastePickerViewModel()
        viewModel.onArtistLikeToggled(1)
        viewModel.onArtistLikeToggled(2)

        assertFalse(viewModel.state.value.canContinue)
        viewModel.onArtistLikeToggled(3)
        assertTrue(viewModel.state.value.canContinue)
    }

    @Test
    fun selecting_genre_filters_and_tapping_again_clears() {
        val viewModel = TastePickerViewModel()

        viewModel.onGenreClick("Rock")
        val filtered = viewModel.state.value
        assertEquals(3, filtered.visibleArtists.size)
        assertTrue(filtered.visibleArtists.all { it.genre == "Rock" })

        viewModel.onGenreClick("Rock")
        assertNull(viewModel.state.value.selectedGenre)
        assertEquals(12, viewModel.state.value.visibleArtists.size)
    }

    @Test
    fun likes_survive_changing_the_genre_filter() {
        val viewModel = TastePickerViewModel()
        viewModel.onArtistLikeToggled(1)

        viewModel.onGenreClick("Jazz")

        assertEquals(setOf(1), viewModel.state.value.likedIds)
        assertEquals(1, viewModel.state.value.likedCount)
    }
}
