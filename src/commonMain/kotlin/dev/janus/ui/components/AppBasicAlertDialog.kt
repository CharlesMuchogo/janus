package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun AppBasicAlertDialog(
    modifier: Modifier = Modifier,
    onDismiss: () -> Unit,
    title: String,
    message: String,
    confirmLabel: String = "OK",
    onConfirm: (() -> Unit)? = null,
)
