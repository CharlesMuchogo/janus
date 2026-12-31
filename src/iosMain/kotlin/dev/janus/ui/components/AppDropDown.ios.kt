package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal actual fun PlatformDropDown(
    modifier: Modifier,
    label: String,
    optionLabels: List<String>,
    selectedText: String,
    hasSelection: Boolean,
    error: String?,
    placeholder: String,
    onOptionSelected: (Int) -> Unit,
) {
    val renderer = NativeComponentRenderers.appDropDown
    if (renderer == null) {
        MissingRendererPlaceholder(modifier, "AppDropDown")
        return
    }

    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = {
            renderer.makeViewController(label, optionLabels, selectedText, hasSelection, error, placeholder, onOptionSelected)
        },
        update = { viewController ->
            renderer.update(viewController, label, optionLabels, selectedText, hasSelection, error, placeholder, onOptionSelected)
        },
    )
}
