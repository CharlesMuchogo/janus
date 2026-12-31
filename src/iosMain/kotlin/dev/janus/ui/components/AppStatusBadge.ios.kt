package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppStatusBadge(
    text: String,
    modifier: Modifier,
    tone: AppTone,
    icon: AppIcon?,
) {
    val renderer = NativeComponentRenderers.appStatusBadge
    if (renderer == null) {
        warnMissingRenderer("AppStatusBadge")
        ComposeAppStatusBadge(text = text, modifier = modifier, tone = tone, icon = icon)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_CONTENT,
        factory = { renderer.makeViewController(text, tone.rendererKey, icon?.systemName) },
        update = { viewController -> renderer.update(viewController, text, tone.rendererKey, icon?.systemName) },
    )
}
