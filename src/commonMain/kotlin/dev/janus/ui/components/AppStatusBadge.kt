package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppStatusBadge(
    text: String,
    modifier: Modifier = Modifier,
    tone: AppTone = AppTone.ACCENT,
    icon: AppIcon? = null,
)
