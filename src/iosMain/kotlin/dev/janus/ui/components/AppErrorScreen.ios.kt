package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppErrorScreen(
    modifier: Modifier,
    message: String,
    retryLabel: String,
    icon: AppIcon,
    onRetry: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appErrorScreen
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppErrorScreen")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(message, retryLabel, icon.systemName, onRetry) },
        update = { viewController -> renderer.update(viewController, message, retryLabel, icon.systemName, onRetry) },
    )
}
