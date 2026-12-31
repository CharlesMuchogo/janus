package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppFilterChip(
    modifier: Modifier,
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appFilterChip
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppFilterChip")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_CONTENT,
        factory = { renderer.makeViewController(text, isSelected, onClick) },
        update = { viewController -> renderer.update(viewController, text, isSelected, onClick) },
    )
}
