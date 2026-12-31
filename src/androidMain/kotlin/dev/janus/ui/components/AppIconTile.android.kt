package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun AppIconTile(
    icon: AppIcon,
    modifier: Modifier,
    tone: AppTone,
    circular: Boolean,
    size: Dp,
    contentDescription: String?,
) {
    ComposeAppIconTile(
        icon = icon,
        modifier = modifier,
        tone = tone,
        circular = circular,
        size = size,
        contentDescription = contentDescription,
    )
}
