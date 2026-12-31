package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
expect fun AppIconTile(
    icon: AppIcon,
    modifier: Modifier = Modifier,
    tone: AppTone = AppTone.ACCENT,
    circular: Boolean = false,
    size: Dp = 40.dp,
    contentDescription: String? = null,
)
