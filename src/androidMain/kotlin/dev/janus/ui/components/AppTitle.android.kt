package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppTitle(
    text: String,
    modifier: Modifier,
    style: AppTitleStyle,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    ComposeAppTitle(
        text = text,
        modifier = modifier,
        style = style,
        actionLabel = actionLabel,
        onAction = onAction,
    )
}
