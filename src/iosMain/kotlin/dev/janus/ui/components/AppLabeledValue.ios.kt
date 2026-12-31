package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppLabeledValue(
    modifier: Modifier,
    title: String,
    text: String,
) {
    val renderer = NativeComponentRenderers.appLabeledValue
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppLabeledValue")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(title, text) },
        update = { viewController -> renderer.update(viewController, title, text) },
    )
}
