package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppPromptCard(
    title: String,
    subtitle: String,
    actionLabel: String,
    modifier: Modifier = Modifier,
    icon: AppIcon = AppIcon.VERIFIED,
    tone: AppTone = AppTone.ACCENT,
    onClose: (() -> Unit)? = null,
    onClick: () -> Unit,
)
