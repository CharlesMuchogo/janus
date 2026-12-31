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
    ComposePlatformDropDown(
        modifier = modifier,
        label = label,
        optionLabels = optionLabels,
        selectedText = selectedText,
        hasSelection = hasSelection,
        error = error,
        placeholder = placeholder,
        onOptionSelected = onOptionSelected,
    )
}
