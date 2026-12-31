package dev.janus.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun AppIconTile(
    icon: AppIcon,
    modifier: Modifier,
    tone: AppTone,
    size: Dp,
    contentDescription: String?,
) {
    val renderer = NativeComponentRenderers.appIconTile
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppIconTile")
        return
    }

    NativeHostedView(
        modifier = modifier.size(size),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(icon.systemName, tone.rendererKey, contentDescription) },
        update = { viewController ->
            renderer.update(viewController, icon.systemName, tone.rendererKey, contentDescription)
        },
    )
}
