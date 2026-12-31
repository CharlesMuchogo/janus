package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier

@Composable
actual fun AppActionSheet(
    title: String,
    actions: List<AppSheetAction>,
    onDismiss: () -> Unit,
    message: String?,
    cancelLabel: String,
) {
    val renderer = NativeComponentRenderers.appActionSheet
    if (renderer == null) {
        warnMissingRenderer("AppActionSheet")
        ComposeAppActionSheet(title = title, actions = actions, onDismiss = onDismiss, message = message, cancelLabel = cancelLabel)
        return
    }

    val currentActions by rememberUpdatedState(actions)
    val currentOnDismiss by rememberUpdatedState(onDismiss)
    val labels = actions.map { it.label }
    val destructive = actions.map { it.destructive }
    DisposableEffect(title, message, labels, destructive, cancelLabel) {
        renderer.present(
            title,
            message,
            labels,
            destructive,
            cancelLabel,
            { index ->
                val action = currentActions.getOrNull(index)
                currentOnDismiss()
                action?.onClick?.invoke()
            },
            { currentOnDismiss() },
        )
        onDispose { renderer.dismiss() }
    }
}
