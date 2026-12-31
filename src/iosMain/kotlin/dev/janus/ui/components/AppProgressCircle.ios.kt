package dev.janus.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
internal actual fun PlatformProgressCircle(
    label: String,
    progress: Float,
    modifier: Modifier,
    size: Dp,
    strokeWidth: Dp,
    onClick: (() -> Unit)?,
) {
    val renderer = NativeComponentRenderers.appProgressCircle
    if (renderer == null) {
        warnMissingRenderer("AppProgressCircle")
        ComposePlatformProgressCircle(label = label, progress = progress, modifier = modifier, size = size, strokeWidth = strokeWidth, onClick = onClick)
        return
    }

    val lineWidth = strokeWidth.value.toDouble()
    val progressValue = progress.toDouble()
    NativeHostedView(
        modifier = modifier.size(size),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController(label, progressValue, lineWidth, onClick) },
        update = { viewController -> renderer.update(viewController, label, progressValue, lineWidth, onClick) },
    )
}
