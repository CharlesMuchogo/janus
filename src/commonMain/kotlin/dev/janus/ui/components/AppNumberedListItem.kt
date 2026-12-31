package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppNumberedListItem(
    modifier: Modifier = Modifier,
    index: String,
    text: String,
    isNumbered: Boolean = true,
    onClick: () -> Unit = {},
    onDelete: (() -> Unit)? = null,
)
