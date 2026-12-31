package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppKeyboard(
    modifier: Modifier,
    enabled: Boolean,
    onClick: (String) -> Unit,
    onDelete: () -> Unit,
) {
    ComposeAppKeyboard(
        modifier = modifier,
        enabled = enabled,
        onClick = onClick,
        onDelete = onDelete,
    )
}
