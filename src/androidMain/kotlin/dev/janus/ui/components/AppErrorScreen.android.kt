package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppErrorScreen(
    modifier: Modifier,
    message: String,
    retryLabel: String,
    icon: AppIcon,
    onRetry: () -> Unit,
) {
    ComposeAppErrorScreen(
        modifier = modifier,
        message = message,
        retryLabel = retryLabel,
        icon = icon,
        onRetry = onRetry,
    )
}
