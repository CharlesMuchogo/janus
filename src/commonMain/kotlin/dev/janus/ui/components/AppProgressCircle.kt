package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun AppProgressCircle(
    label: String,
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 100.dp,
    strokeWidth: Dp = 8.dp,
    onClick: (() -> Unit)? = null,
) {
    PlatformProgressCircle(
        label = label,
        progress = progress.coerceIn(0f, 1f),
        modifier = modifier,
        size = size,
        strokeWidth = strokeWidth,
        onClick = onClick,
    )
}

@Composable
internal expect fun PlatformProgressCircle(
    label: String,
    progress: Float,
    modifier: Modifier,
    size: Dp,
    strokeWidth: Dp,
    onClick: (() -> Unit)?,
)
