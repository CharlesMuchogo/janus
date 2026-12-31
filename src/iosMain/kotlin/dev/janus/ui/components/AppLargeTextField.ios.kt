package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
internal actual fun PlatformLargeTextField(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    label: String,
    error: String?,
    required: Boolean,
    enabled: Boolean,
    minLines: Int,
    counter: CharacterCounter?,
) {
    val renderer = NativeComponentRenderers.appLargeTextField
    if (renderer == null) {
        warnMissingRenderer("AppLargeTextField")
        ComposePlatformLargeTextField(value = value, placeholder = placeholder, onValueChange = onValueChange, modifier = modifier, label = label, error = error, required = required, enabled = enabled, minLines = minLines, counter = counter)
        return
    }

    val counterText = counter?.text
    val counterIsError = counter?.isBelowMinimum == true
    NativeHostedView(
        modifier = modifier,
        sizing = NativeSizing.FIT_HEIGHT,
        factory = {
            renderer.makeViewController(
                value,
                placeholder,
                onValueChange,
                label,
                error,
                required,
                enabled,
                minLines,
                counterText,
                counterIsError,
            )
        },
        update = { viewController ->
            renderer.update(
                viewController,
                value,
                placeholder,
                onValueChange,
                label,
                error,
                required,
                enabled,
                minLines,
                counterText,
                counterIsError,
            )
        },
    )
}
