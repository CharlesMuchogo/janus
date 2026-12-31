package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier

@Composable
internal actual fun PlatformSnackbar(
    message: String?,
    isError: Boolean,
    alignBottom: Boolean,
    onDismiss: () -> Unit,
    modifier: Modifier,
) {
    val renderer = NativeComponentRenderers.appSnackbar
    if (renderer == null) {
        warnMissingRenderer("AppSnackbar")
        ComposePlatformSnackbar(message = message, isError = isError, alignBottom = alignBottom, onDismiss = onDismiss, modifier = modifier)
        return
    }

    val currentOnDismiss by rememberUpdatedState(onDismiss)
    DisposableEffect(message, isError, alignBottom) {
        if (message != null) renderer.show(message, isError, alignBottom) { currentOnDismiss() }
        onDispose { renderer.hide() }
    }
}
