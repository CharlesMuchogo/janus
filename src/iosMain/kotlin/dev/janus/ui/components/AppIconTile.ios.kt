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
    circular: Boolean,
    size: Dp,
    contentDescription: String?,
) {
    val renderer = NativeComponentRenderers.appIconTile
    if (renderer == null) {
        warnMissingRenderer("AppIconTile")
        ComposeAppIconTile(icon = icon, modifier = modifier, tone = tone, circular = circular, size = size, contentDescription = contentDescription)
        return
    }

    NativeHostedView(
        modifier = modifier.size(size),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(icon.systemName, tone.rendererKey, circular, contentDescription) },
        update = { viewController ->
            renderer.update(viewController, icon.systemName, tone.rendererKey, circular, contentDescription)
        },
    )
}
