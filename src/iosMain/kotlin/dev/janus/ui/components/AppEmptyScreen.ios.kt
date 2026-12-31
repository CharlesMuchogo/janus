package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppEmptyScreen(
    modifier: Modifier,
    message: String,
    icon: AppIcon,
    tone: AppTone,
    actionLabel: String?,
    onAction: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appEmptyScreen
    if (renderer == null) {
        warnMissingRenderer("AppEmptyScreen")
        ComposeAppEmptyScreen(modifier = modifier, message = message, icon = icon, tone = tone, actionLabel = actionLabel, onAction = onAction)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(message, icon.systemName, tone.rendererKey, actionLabel, onAction) },
        update = { viewController -> renderer.update(viewController, message, icon.systemName, tone.rendererKey, actionLabel, onAction) },
    )
}
