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
    ComposePlatformLargeTextField(
        value = value,
        placeholder = placeholder,
        onValueChange = onValueChange,
        modifier = modifier,
        label = label,
        error = error,
        required = required,
        enabled = enabled,
        minLines = minLines,
        counter = counter,
    )
}
