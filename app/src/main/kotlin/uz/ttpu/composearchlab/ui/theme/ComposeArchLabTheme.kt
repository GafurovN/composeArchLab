package uz.ttpu.composearchlab.ui.theme

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

private val LabColors = darkColorScheme(
    primary = Color(0xFFC4EF89),
    onPrimary = Color(0xFF1B2C0B),
    primaryContainer = Color(0xFF33492A),
    onPrimaryContainer = Color(0xFFD7F4BA),
    secondaryContainer = Color(0xFF3B5035),
    onSecondaryContainer = Color(0xFFE1F3D9),
    background = Color(0xFF111714),
    onBackground = Color(0xFFF0F3EC),
    surface = Color(0xFF111714),
    onSurface = Color(0xFFF0F3EC),
    surfaceVariant = Color(0xFF29352E),
    onSurfaceVariant = Color(0xFFBFCBC2),
    surfaceContainer = Color(0xFF1C2720),
    surfaceContainerHigh = Color(0xFF243229),
    outline = Color(0xFF85938A),
    outlineVariant = Color(0xFF3D4C42),
)

@Composable
fun ComposeArchLabTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = LabColors, content = content)
}

@Composable
internal fun LabPreview(content: @Composable () -> Unit) {
    ComposeArchLabTheme {
        Surface(modifier = Modifier.fillMaxWidth(), content = content)
    }
}
