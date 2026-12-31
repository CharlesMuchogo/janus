package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppLabeledValue(
    modifier: Modifier,
    title: String,
    text: String,
) {
    ComposeAppLabeledValue(
        modifier = modifier,
        title = title,
        text = text,
    )
}
