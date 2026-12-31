package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppTitle(
    text: String,
    modifier: Modifier,
    style: AppTitleStyle,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appTitle
    if (renderer == null) {
        warnMissingRenderer("AppTitle")
        ComposeAppTitle(text = text, modifier = modifier, style = style, actionLabel = actionLabel, onAction = onAction)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = if (style == AppTitleStyle.TOP_BAR) NativeSizing.FIT_CONTENT else NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(text, style.rendererKey, actionLabel, onAction) },
        update = { viewController -> renderer.update(viewController, text, style.rendererKey, actionLabel, onAction) },
    )
}
