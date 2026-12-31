package dev.janus.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
actual fun AppBackButton(
    modifier: Modifier,
    contentDescription: String,
    onClick: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appBackButton
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppBackButton")
        return
    }

    NativeHostedView(
        modifier = modifier.size(44.dp),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(contentDescription, onClick) },
        update = { viewController -> renderer.update(viewController, contentDescription, onClick) },
    )
}
