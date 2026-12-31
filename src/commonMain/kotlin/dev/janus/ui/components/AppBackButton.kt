package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppBackButton(
    modifier: Modifier = Modifier,
    contentDescription: String = "Back",
    inverted: Boolean = false,
    onClick: () -> Unit,
)
