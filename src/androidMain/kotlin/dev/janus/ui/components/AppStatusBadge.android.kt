package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppStatusBadge(
    text: String,
    modifier: Modifier,
    tone: AppTone,
    icon: AppIcon?,
) {
    ComposeAppStatusBadge(
        text = text,
        modifier = modifier,
        tone = tone,
        icon = icon,
    )
}
