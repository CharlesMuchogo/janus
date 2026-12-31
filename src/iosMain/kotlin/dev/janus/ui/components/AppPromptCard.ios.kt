package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppPromptCard(
    title: String,
    subtitle: String,
    actionLabel: String,
    modifier: Modifier,
    icon: AppIcon,
    tone: AppTone,
    onClose: (() -> Unit)?,
    onClick: () -> Unit,
) {
    val renderer = NativeComponentRenderers.appPromptCard
    if (renderer == null) {
        warnMissingRenderer("AppPromptCard")
        ComposeAppPromptCard(title = title, subtitle = subtitle, actionLabel = actionLabel, modifier = modifier, icon = icon, tone = tone, onClose = onClose, onClick = onClick)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = {
            renderer.makeViewController(title, subtitle, actionLabel, icon.systemName, tone.rendererKey, onClose, onClick)
        },
        update = { viewController ->
            renderer.update(viewController, title, subtitle, actionLabel, icon.systemName, tone.rendererKey, onClose, onClick)
        },
    )
}
