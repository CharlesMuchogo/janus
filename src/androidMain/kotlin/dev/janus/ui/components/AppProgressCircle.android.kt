package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
internal actual fun PlatformProgressCircle(
    label: String,
    progress: Float,
    modifier: Modifier,
    size: Dp,
    strokeWidth: Dp,
    onClick: (() -> Unit)?,
) {
    ComposePlatformProgressCircle(
        label = label,
        progress = progress,
        modifier = modifier,
        size = size,
        strokeWidth = strokeWidth,
        onClick = onClick,
    )
}
