package dev.janus.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
actual fun AppCircularProgressIndicator(
    modifier: Modifier,
    size: Dp,
) {
    val renderer = NativeComponentRenderers.appCircularProgressIndicator
    if (renderer == null) {
        warnMissingRenderer("AppCircularProgressIndicator")
        ComposeAppCircularProgressIndicator(modifier = modifier, size = size)
        return
    }

    NativeHostedView(
        modifier = modifier.size(size),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController() },
        update = {},
    )
}
