package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.Modifier

@Composable
actual fun AppBasicAlertDialog(
    modifier: Modifier,
    onDismiss: () -> Unit,
    title: String,
    message: String,
    confirmLabel: String,
    onConfirm: (() -> Unit)?,
) {
    val renderer = NativeComponentRenderers.appBasicAlertDialog
    if (renderer == null) {
        warnMissingRenderer("AppBasicAlertDialog")
        ComposeAppBasicAlertDialog(modifier = modifier, onDismiss = onDismiss, title = title, message = message, confirmLabel = confirmLabel, onConfirm = onConfirm)
        return
    }

    DisposableEffect(title, message, confirmLabel) {
        renderer.present(title, message, confirmLabel, onDismiss, onConfirm)
        onDispose { renderer.dismiss() }
    }
}
