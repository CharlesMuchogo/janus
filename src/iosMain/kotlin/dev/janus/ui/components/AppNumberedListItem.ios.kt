package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
actual fun AppNumberedListItem(
    modifier: Modifier,
    index: String,
    text: String,
    isNumbered: Boolean,
    onClick: () -> Unit,
    onDelete: (() -> Unit)?,
) {
    val renderer = NativeComponentRenderers.appNumberedListItem
    if (renderer == null) {
        warnMissingRenderer("AppNumberedListItem")
        ComposeAppNumberedListItem(modifier = modifier, index = index, text = text, isNumbered = isNumbered, onClick = onClick, onDelete = onDelete)
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = { renderer.makeViewController(index, text, isNumbered, onClick, onDelete) },
        update = { viewController -> renderer.update(viewController, index, text, isNumbered, onClick, onDelete) },
    )
}
