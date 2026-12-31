package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppKeyboard(
    modifier: Modifier,
    enabled: Boolean,
    onClick: (String) -> Unit,
    onDelete: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appKeyboard
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppKeyboard")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(enabled, onClick, onDelete) },
        update = { viewController -> renderer.update(viewController, enabled, onClick, onDelete) },
    )
}
