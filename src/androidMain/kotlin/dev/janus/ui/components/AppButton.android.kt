package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppButton(
    text: String,
    enabled: Boolean,
    loading: Boolean,
    loadingText: String,
    style: AppButtonStyle,
    modifier: Modifier,
    onClick: () -> Unit,
) {
    ComposeAppButton(
        text = text,
        enabled = enabled,
        loading = loading,
        loadingText = loadingText,
        style = style,
        modifier = modifier,
        onClick = onClick,
    )
}
