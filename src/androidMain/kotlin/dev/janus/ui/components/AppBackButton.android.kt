package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppBackButton(
    modifier: Modifier,
    contentDescription: String,
    inverted: Boolean,
    onClick: () -> Unit,
) {
    ComposeAppBackButton(
        modifier = modifier,
        contentDescription = contentDescription,
        inverted = inverted,
        onClick = onClick,
    )
}
