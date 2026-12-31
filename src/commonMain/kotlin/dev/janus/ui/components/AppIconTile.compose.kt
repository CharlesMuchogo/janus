package dev.janus.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.Dp

@Composable
internal fun ComposeAppIconTile(
    icon: AppIcon,
    modifier: Modifier,
    tone: AppTone,
    circular: Boolean,
    size: Dp,
    contentDescription: String?,
) {
    val colors = tone.colors(MaterialTheme.colorScheme)
    Box(
        modifier = modifier.size(size).clip(if (circular) CircleShape else RoundedCornerShape(size * 0.3f)).background(colors.container),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = icon.toImageVector(),
            contentDescription = contentDescription,
            tint = colors.content,
            modifier = Modifier.size(size * 0.55f),
        )
    }
}
