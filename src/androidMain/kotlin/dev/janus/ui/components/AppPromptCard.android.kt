package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppPromptCard(
    title: String,
    subtitle: String,
    actionLabel: String,
    modifier: Modifier,
    icon: AppIcon,
    tone: AppTone,
    onClose: (() -> Unit)?,
    onClick: () -> Unit,
) {
    ComposeAppPromptCard(
        title = title,
        subtitle = subtitle,
        actionLabel = actionLabel,
        modifier = modifier,
        icon = icon,
        tone = tone,
        onClose = onClose,
        onClick = onClick,
    )
}
