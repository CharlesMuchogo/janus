package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppEmptyScreen(
    modifier: Modifier,
    message: String,
    icon: AppIcon,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appEmptyScreen
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppEmptyScreen")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(message, icon.systemName, actionLabel, onAction) },
        update = { viewController -> renderer.update(viewController, message, icon.systemName, actionLabel, onAction) },
    )
}
