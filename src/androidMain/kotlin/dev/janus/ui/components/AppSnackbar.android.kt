package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal actual fun PlatformSnackbar(
    message: String?,
    isError: Boolean,
    alignBottom: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier,
) {
    ComposePlatformSnackbar(
        message = message,
        isError = isError,
        alignBottom = alignBottom,
        onDismiss = onDismiss,
        modifier = modifier,
    )
}
