package dev.janus.ui.components

import androidx.compose.runtime.Composable

@Composable
actual fun AppActionSheet(
    title: String,
    actions: List<AppSheetAction>,
    onDismiss: () -> Unit,
    message: String?,
    cancelLabel: String,
) {
    ComposeAppActionSheet(
        title = title,
        actions = actions,
        onDismiss = onDismiss,
        message = message,
        cancelLabel = cancelLabel,
    )
}
