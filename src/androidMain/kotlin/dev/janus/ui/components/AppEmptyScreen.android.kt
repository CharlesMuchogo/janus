package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppEmptyScreen(
    modifier: Modifier,
    message: String,
    icon: AppIcon,
    tone: AppTone,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    ComposeAppEmptyScreen(
        modifier = modifier,
        message = message,
        icon = icon,
        tone = tone,
        actionLabel = actionLabel,
        onAction = onAction,
    )
}
