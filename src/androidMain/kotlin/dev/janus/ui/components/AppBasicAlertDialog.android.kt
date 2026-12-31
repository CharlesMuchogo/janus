package dev.janus.ui.components

import androidx.compose.runtime.Composable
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
    ComposeAppBasicAlertDialog(
        modifier = modifier,
        onDismiss = onDismiss,
        title = title,
        message = message,
        confirmLabel = confirmLabel,
        onConfirm = onConfirm,
    )
}
