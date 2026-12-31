package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppFilterChip(
    modifier: Modifier,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    ComposeAppFilterChip(
        modifier = modifier,
        text = text,
        isSelected = isSelected,
        onClick = onClick,
    )
}
