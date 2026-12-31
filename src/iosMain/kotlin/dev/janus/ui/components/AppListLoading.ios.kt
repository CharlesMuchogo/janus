package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppListLoading(
    modifier: Modifier,
    rows: Int,
) {
    val renderer = NativeComponentRenderers.appListLoading
    if (renderer == null) {
        warnMissingRenderer("AppListLoading")
        ComposeAppListLoading(modifier = modifier, rows = rows)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(rows) },
        update = { viewController -> renderer.update(viewController, rows) },
    )
}
