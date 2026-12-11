package uz.ttpu.composearchlab.ui.taste

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import uz.ttpu.composearchlab.R
import uz.ttpu.composearchlab.ui.theme.LabPreview

@Composable
fun TastePickerBottomBar(
    likedCount: Int,
    required: Int,
    canContinue: Boolean,
    onContinueClick: () -> Unit,
    onSkipClick: () -> Unit,
) {
    val progress = (likedCount.toFloat() / required.coerceAtLeast(1)).coerceIn(0f, 1f)
    val progressLabel = stringResource(R.string.likes_progress, likedCount, required)

    Surface(
        modifier = Modifier.fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
    ) {
        Row(
            modifier = Modifier.padding(start = 16.dp, top = 8.dp, end = 12.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier.size(46.dp).clearAndSetSemantics { contentDescription = progressLabel },
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(
                    progress = { progress },
                    modifier = Modifier.size(44.dp),
                    strokeWidth = 3.dp,
                    trackColor = MaterialTheme.colorScheme.outlineVariant,
                )
                Text(likedCount.toString(), style = MaterialTheme.typography.titleMedium)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.pick_artists, required),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                )
                TextButton(onClick = onSkipClick) { Text(stringResource(R.string.later)) }
            }
            Button(onClick = onContinueClick, enabled = canContinue) {
                Text(stringResource(R.string.continue_label))
            }
        }
    }
}

@Preview(name = "0 likes", widthDp = 360, showBackground = true)
@Composable
private fun NoLikesPreview() = BottomBarPreview(likedCount = 0)

@Preview(name = "2 likes", widthDp = 360, showBackground = true)
@Composable
private fun TwoLikesPreview() = BottomBarPreview(likedCount = 2)

@Preview(name = "3 likes", widthDp = 360, showBackground = true)
@Composable
private fun ThreeLikesPreview() = BottomBarPreview(likedCount = 3)

@Composable
private fun BottomBarPreview(likedCount: Int) {
    LabPreview {
        TastePickerBottomBar(likedCount, REQUIRED_LIKES, likedCount >= REQUIRED_LIKES, {}, {})
    }
}
