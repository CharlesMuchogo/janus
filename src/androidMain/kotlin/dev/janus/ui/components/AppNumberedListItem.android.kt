package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppNumberedListItem(
    modifier: Modifier,
    index: String,
    text: String,
    isNumbered: Boolean,
    onClick: () -> Unit,
    onDelete: (() -> Unit)?,
) {
    ComposeAppNumberedListItem(
        modifier = modifier,
        index = index,
        text = text,
        isNumbered = isNumbered,
        onClick = onClick,
        onDelete = onDelete,
    )
}
