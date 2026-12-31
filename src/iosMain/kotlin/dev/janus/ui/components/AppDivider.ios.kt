package dev.janus.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
actual fun AppDivider(
    modifier: Modifier,
    startIndent: Dp,
) {
    val renderer = NativeComponentRenderers.appDivider
    if (renderer == null) {
        warnMissingRenderer("AppDivider")
        ComposeAppDivider(modifier = modifier, startIndent = startIndent)
        return
    }

    NativeHostedView(
        modifier = modifier.padding(start = startIndent).fillMaxWidth().height(1.dp),
        sizing = NativeSizing.FILL,
        factory = { renderer.makeViewController() },
        update = {},
    )
}
