package dev.janus.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun <T> AppDropDown(
    modifier: Modifier = Modifier,
    label: String = "",
    options: List<T>,
    selectedOption: TextFieldState,
    placeholder: String = "",
    optionLabel: (T) -> String = { it.toString() },
    onOptionSelected: (T) -> Unit,
) {
    PlatformDropDown(
        modifier = modifier,
        label = label,
        optionLabels = options.map(optionLabel),
        selectedText = selectedOption.text,
        hasSelection = selectedOption.isSelected,
        error = selectedOption.error,
        placeholder = placeholder,
        onOptionSelected = { index -> options.getOrNull(index)?.let(onOptionSelected) },
    )
}

@Composable
internal expect fun PlatformDropDown(
    modifier: Modifier,
    label: String,
    optionLabels: List<String>,
    selectedText: String,
    hasSelection: Boolean,
    error: String?,
    placeholder: String,
    onOptionSelected: (Int) -> Unit,
)
